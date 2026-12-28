// default package

import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u7f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u7f(int i, d8f[] d8fVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = d8fVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        blf blfVar;
        CharSequence text;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.v(i + 1, (d8f[]) obj);
                break;
            case 1:
                ((sff) obj).w.E0(i);
                break;
            case 2:
                lhf lhfVar = (lhf) obj;
                lhfVar.J.setSignalBarCount(i);
                yjf yjfVar = lhfVar.w;
                if (i <= 1) {
                    if (yjfVar.c0 != 3) {
                        yjfVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(yjfVar.L, yv7.d4);
                        yjfVar.S = ofInt;
                        ofInt.addUpdateListener(new wjf(yjfVar, (byte) 2));
                        yjfVar.S.setDuration(500L);
                        yjfVar.S.start();
                    }
                    lhfVar.J.c(true);
                    break;
                } else {
                    if (yjfVar.c0 != 2) {
                        yjfVar.c0 = 2;
                        yjfVar.c();
                        ValueAnimator valueAnimator = yjfVar.S;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            yjfVar.S.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(yjfVar.L, 0);
                        yjfVar.S = ofInt2;
                        ofInt2.addUpdateListener(new wjf(yjfVar, (byte) 0));
                        yjfVar.S.setDuration(500L);
                        yjfVar.S.start();
                    }
                    lhfVar.J.c(false);
                    break;
                }
            case 3:
                blf blfVar2 = (blf) obj;
                ykf ykfVar = blfVar2.a;
                if (blfVar2.v0) {
                    if (i == 0) {
                        String trim = ykfVar.n.trim();
                        if (!trim.isEmpty()) {
                            tg4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = ykfVar.b;
                            ykfVar.f("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.p3(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = ykfVar.n.trim();
                        if (!trim2.isEmpty()) {
                            tg4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = ykfVar.b;
                            ykfVar.f("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.p3(trim2, new lw1(chatActivityEnterView2, (byte) 24));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = ykfVar.b;
                                if (ykfVar.c == 2) {
                                    cVar3.e();
                                    yv1 yv1Var = cVar3.a.H3;
                                    if (yv1Var != null) {
                                        yv1Var.presentFragment(new xwa());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = blfVar2.l1;
                                float f3 = rectF.left;
                                float f4 = rectF.top;
                                float f5 = blfVar2.p1;
                                new RectF(f3, f4 + f5, rectF.right, rectF.bottom + f5);
                                if (!ykfVar.n.trim().isEmpty() && (blfVar = ykfVar.h) != null) {
                                    c cVar4 = ykfVar.b;
                                    pkf pkfVar = new pkf(ykfVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.H3 != null) {
                                        RectF rectF2 = new RectF();
                                        blfVar.l(rectF2);
                                        zkf zkfVar = new zkf(blfVar, blfVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + blfVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + blfVar.getTop());
                                        zkfVar.setAlpha(0.0f);
                                        chatActivityEnterView3.e2.addView(zkfVar, layoutParams);
                                        zkfVar.post(new sg7((Object) cVar4, (Object) zkfVar, (Object) new u6g(blfVar), (Object) pkfVar, (Object) blfVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (ykfVar.h != null && ykfVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ki6.M0(2131744789, null));
                            boolean M = DictationAsr.M();
                            int i2 = M ? 0 : -1;
                            for (int i3 = 0; i3 < c0.length; i3++) {
                                arrayList.add(mq3.r(c0[i3]));
                                if (!M && i2 < 0 && DictationAsr.Q(c0[i3])) {
                                    i2 = i3 + 1;
                                }
                            }
                            rkf rkfVar = new rkf(ykfVar, c0, b2);
                            c cVar5 = ykfVar.b;
                            blf blfVar3 = ykfVar.h;
                            ArrayList x = ykf.x(c0, M, rkfVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(blfVar3.W);
                                if (!rectF3.isEmpty()) {
                                    zkf zkfVar2 = new zkf(blfVar3, blfVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + blfVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + blfVar3.getTop());
                                    zkfVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.e2.addView(zkfVar2, layoutParams2);
                                    zkfVar2.post(new bv(cVar5, zkfVar2, new yu9((Object) blfVar3, (byte) 19), arrayList, x, i2, rkfVar));
                                    break;
                                }
                            }
                        }
                    } else if (ykfVar.c == 3 && ykfVar.h != null && ykfVar.N != null) {
                        tg4.b("VoiceLive: review: back to the text before the style");
                        ykfVar.n = ykfVar.N;
                        ykfVar.N = null;
                        ykfVar.h.setStyleIcon(null);
                        ykfVar.h.setStyleLabel(null);
                        ykfVar.h.r(ykfVar.n);
                        break;
                    }
                }
                break;
            case 4:
                eof eofVar = (eof) obj;
                nm.h3(new ame((Object) eofVar, i, (Object) eof.k(eofVar.R, i), (byte) 9));
                break;
            case 5:
                hpf hpfVar = (hpf) obj;
                if (hpfVar.r && !hpfVar.y && i == hpfVar.o0) {
                    hpfVar.postDelayed(hpfVar.p0, 500L);
                    break;
                }
                break;
            case 6:
                lqf lqfVar = (lqf) obj;
                ArrayList arrayList2 = lqfVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) lqfVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i4 = 0; i < arrayList2.size() && i4 < split.length; i4++) {
                            ((psf) arrayList2.get(i)).setText(split[i4]);
                            i++;
                        }
                        lqfVar.l0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                wrf wrfVar = (wrf) obj;
                if (!wrfVar.r && i == wrfVar.N) {
                    wrfVar.P = false;
                    wrfVar.a.j3.O(true);
                    break;
                }
                break;
            case 8:
                awf awfVar = (awf) obj;
                ccf ccfVar = awfVar.a;
                if (i == -1) {
                    if (ccfVar.c0()) {
                        ccfVar.f0();
                        awfVar.n();
                    }
                    awfVar.N = false;
                    break;
                } else if (i == 1) {
                    if (awfVar.O) {
                        awfVar.O = false;
                        ccfVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && ccfVar.c0()) {
                    awfVar.O = true;
                    ccfVar.f0();
                    awfVar.n();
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

    public /* synthetic */ u7f(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
