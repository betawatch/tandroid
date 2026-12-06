// default package

import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class lqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lqc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        vvc vvcVar;
        CharSequence text;
        byte b = this.a;
        byte b2 = 3;
        Object[] objArr = 0;
        byte b3 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((sqc) obj).w.C0(i);
                break;
            case 1:
                msc mscVar = (msc) obj;
                mscVar.G.setSignalBarCount(i);
                vuc vucVar = mscVar.w;
                if (i <= 1) {
                    if (vucVar.W != 3) {
                        vucVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(vucVar.I, yt7.d4);
                        vucVar.P = ofInt;
                        ofInt.addUpdateListener(new tuc(vucVar, (byte) 2));
                        vucVar.P.setDuration(500L);
                        vucVar.P.start();
                    }
                    mscVar.G.c(true);
                    break;
                } else {
                    if (vucVar.W != 2) {
                        vucVar.W = 2;
                        vucVar.c();
                        ValueAnimator valueAnimator = vucVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            vucVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(vucVar.I, 0);
                        vucVar.P = ofInt2;
                        ofInt2.addUpdateListener(new tuc(vucVar, (byte) 0));
                        vucVar.P.setDuration(500L);
                        vucVar.P.start();
                    }
                    mscVar.G.c(false);
                    break;
                }
            case 2:
                vvc vvcVar2 = (vvc) obj;
                svc svcVar = vvcVar2.a;
                if (vvcVar2.s0) {
                    if (i == 0) {
                        String trim = svcVar.n.trim();
                        if (!trim.isEmpty()) {
                            if4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = svcVar.b;
                            svcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i2 = ChatActivityEnterView.W7;
                            chatActivityEnterView.K2(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = svcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            if4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = svcVar.b;
                            svcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i3 = ChatActivityEnterView.W7;
                            chatActivityEnterView2.K2(trim2, new tw1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = svcVar.b;
                                if (svcVar.c == 2) {
                                    cVar3.e();
                                    gw1 gw1Var = cVar3.a.E3;
                                    if (gw1Var != null) {
                                        gw1Var.presentFragment(new jwa());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = vvcVar2.i1;
                                float f = rectF.left;
                                float f2 = rectF.top;
                                float f3 = vvcVar2.m1;
                                new RectF(f, f2 + f3, rectF.right, rectF.bottom + f3);
                                if (!svcVar.n.trim().isEmpty() && (vvcVar = svcVar.h) != null) {
                                    c cVar4 = svcVar.b;
                                    mvc mvcVar = new mvc(svcVar, b3);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF2 = new RectF();
                                        vvcVar.l(rectF2);
                                        tvc tvcVar = new tvc(vvcVar, vvcVar.getContext(), b3);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + vvcVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + vvcVar.getTop());
                                        tvcVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(tvcVar, layoutParams);
                                        tvcVar.post(new cf7((Object) cVar4, (Object) tvcVar, (Object) new mhd(vvcVar), (Object) mvcVar, (Object) vvcVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (svcVar.h != null && svcVar.c == 2) {
                            String[] P = DictationAsr.P();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(fg6.M0(2131744935, null));
                            boolean A = DictationAsr.A();
                            int i4 = A ? 0 : -1;
                            for (int i5 = 0; i5 < P.length; i5++) {
                                arrayList.add(ip3.t(P[i5]));
                                if (!A && i4 < 0 && DictationAsr.E(P[i5])) {
                                    i4 = i5 + 1;
                                }
                            }
                            nvc nvcVar = new nvc(svcVar, P, b3);
                            c cVar5 = svcVar.b;
                            vvc vvcVar3 = svcVar.h;
                            ArrayList w = svc.w(P, A, nvcVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(vvcVar3.T);
                                if (!rectF3.isEmpty()) {
                                    tvc tvcVar2 = new tvc(vvcVar3, vvcVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + vvcVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + vvcVar3.getTop());
                                    tvcVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(tvcVar2, layoutParams2);
                                    tvcVar2.post(new ju(cVar5, tvcVar2, new bu9((Object) vvcVar3, (byte) 13), arrayList, w, i4, nvcVar));
                                    break;
                                }
                            }
                        }
                    } else if (svcVar.c == 3 && svcVar.h != null && svcVar.H != null) {
                        if4.b("VoiceLive: review: back to the text before the style");
                        svcVar.n = svcVar.H;
                        svcVar.H = null;
                        svcVar.h.setStyleIcon(null);
                        svcVar.h.setStyleLabel(null);
                        svcVar.h.r(svcVar.n);
                        break;
                    }
                }
                break;
            case 3:
                yyc yycVar = (yyc) obj;
                ul.e3(new fjc(yycVar, i, yyc.k(yycVar.R, i), b2));
                break;
            case 4:
                c0d c0dVar = (c0d) obj;
                if (c0dVar.r && !c0dVar.y && i == c0dVar.l0) {
                    c0dVar.postDelayed(c0dVar.m0, 500L);
                    break;
                }
                break;
            case 5:
                d1d d1dVar = (d1d) obj;
                ArrayList arrayList2 = d1dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) d1dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i6 = 0; i < arrayList2.size() && i6 < split.length; i6++) {
                            ((i3d) arrayList2.get(i)).setText(split[i6]);
                            i++;
                        }
                        d1dVar.d0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 6:
                m2d m2dVar = (m2d) obj;
                if (!m2dVar.r && i == m2dVar.K) {
                    m2dVar.M = false;
                    m2dVar.a.h3.O(true);
                    break;
                }
                break;
            case 7:
                v6d v6dVar = (v6d) obj;
                inc incVar = v6dVar.a;
                if (i == -1) {
                    if (incVar.c0()) {
                        incVar.f0();
                        v6dVar.n();
                    }
                    v6dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (v6dVar.L) {
                        v6dVar.L = false;
                        incVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && incVar.c0()) {
                    v6dVar.L = true;
                    incVar.f0();
                    v6dVar.n();
                    break;
                }
                break;
            default:
                try {
                    ((z) obj).h(i);
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
