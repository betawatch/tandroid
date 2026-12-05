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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eqc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ovc ovcVar;
        CharSequence text;
        byte b = this.a;
        byte b2 = 3;
        Object[] objArr = 0;
        byte b3 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((lqc) obj).w.C0(i);
                break;
            case 1:
                esc escVar = (esc) obj;
                escVar.G.setSignalBarCount(i);
                ouc oucVar = escVar.w;
                if (i <= 1) {
                    if (oucVar.W != 3) {
                        oucVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(oucVar.I, rt7.d4);
                        oucVar.P = ofInt;
                        ofInt.addUpdateListener(new muc(oucVar, (byte) 2));
                        oucVar.P.setDuration(500L);
                        oucVar.P.start();
                    }
                    escVar.G.c(true);
                    break;
                } else {
                    if (oucVar.W != 2) {
                        oucVar.W = 2;
                        oucVar.c();
                        ValueAnimator valueAnimator = oucVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            oucVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(oucVar.I, 0);
                        oucVar.P = ofInt2;
                        ofInt2.addUpdateListener(new muc(oucVar, (byte) 0));
                        oucVar.P.setDuration(500L);
                        oucVar.P.start();
                    }
                    escVar.G.c(false);
                    break;
                }
            case 2:
                ovc ovcVar2 = (ovc) obj;
                lvc lvcVar = ovcVar2.a;
                if (ovcVar2.s0) {
                    if (i == 0) {
                        String trim = lvcVar.n.trim();
                        if (!trim.isEmpty()) {
                            ef4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = lvcVar.b;
                            lvcVar.i("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i2 = ChatActivityEnterView.Y7;
                            chatActivityEnterView.K2(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = lvcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            ef4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = lvcVar.b;
                            lvcVar.i("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i3 = ChatActivityEnterView.Y7;
                            chatActivityEnterView2.K2(trim2, new ow1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = lvcVar.b;
                                if (lvcVar.c == 2) {
                                    cVar3.e();
                                    bw1 bw1Var = cVar3.a.E3;
                                    if (bw1Var != null) {
                                        bw1Var.presentFragment(new bwa());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = ovcVar2.i1;
                                float f = rectF.left;
                                float f2 = rectF.top;
                                float f3 = ovcVar2.m1;
                                new RectF(f, f2 + f3, rectF.right, rectF.bottom + f3);
                                if (!lvcVar.n.trim().isEmpty() && (ovcVar = lvcVar.h) != null) {
                                    c cVar4 = lvcVar.b;
                                    fvc fvcVar = new fvc(lvcVar, b3);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF2 = new RectF();
                                        ovcVar.l(rectF2);
                                        mvc mvcVar = new mvc(ovcVar, ovcVar.getContext(), b3);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + ovcVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + ovcVar.getTop());
                                        mvcVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(mvcVar, layoutParams);
                                        mvcVar.post(new ze7((Object) cVar4, (Object) mvcVar, (Object) new qt9((Object) ovcVar, (byte) 18), (Object) fvcVar, (Object) ovcVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (lvcVar.h != null && lvcVar.c == 2) {
                            String[] P = DictationAsr.P();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ag6.M0(2131744934, null));
                            boolean A = DictationAsr.A();
                            int i4 = A ? 0 : -1;
                            for (int i5 = 0; i5 < P.length; i5++) {
                                arrayList.add(dp3.t(P[i5]));
                                if (!A && i4 < 0 && DictationAsr.E(P[i5])) {
                                    i4 = i5 + 1;
                                }
                            }
                            gvc gvcVar = new gvc(lvcVar, P, b3);
                            c cVar5 = lvcVar.b;
                            ovc ovcVar3 = lvcVar.h;
                            ArrayList w = lvc.w(P, A, gvcVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(ovcVar3.T);
                                if (!rectF3.isEmpty()) {
                                    mvc mvcVar2 = new mvc(ovcVar3, ovcVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + ovcVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + ovcVar3.getTop());
                                    mvcVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(mvcVar2, layoutParams2);
                                    mvcVar2.post(new eu(cVar5, mvcVar2, new p35(ovcVar3), arrayList, w, i4, gvcVar));
                                    break;
                                }
                            }
                        }
                    } else if (lvcVar.c == 3 && lvcVar.h != null && lvcVar.H != null) {
                        ef4.b("VoiceLive: review: back to the text before the style");
                        lvcVar.n = lvcVar.H;
                        lvcVar.H = null;
                        lvcVar.h.setStyleIcon(null);
                        lvcVar.h.setStyleLabel(null);
                        lvcVar.h.r(lvcVar.n);
                        break;
                    }
                }
                break;
            case 3:
                ryc rycVar = (ryc) obj;
                pl.e3(new yic(rycVar, i, ryc.k(rycVar.R, i), b2));
                break;
            case 4:
                vzc vzcVar = (vzc) obj;
                if (vzcVar.r && !vzcVar.y && i == vzcVar.l0) {
                    vzcVar.postDelayed(vzcVar.m0, 500L);
                    break;
                }
                break;
            case 5:
                w0d w0dVar = (w0d) obj;
                ArrayList arrayList2 = w0dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) w0dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i6 = 0; i < arrayList2.size() && i6 < split.length; i6++) {
                            ((b3d) arrayList2.get(i)).setText(split[i6]);
                            i++;
                        }
                        w0dVar.d0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 6:
                f2d f2dVar = (f2d) obj;
                if (!f2dVar.r && i == f2dVar.K) {
                    f2dVar.M = false;
                    f2dVar.a.g3.O(true);
                    break;
                }
                break;
            case 7:
                o6d o6dVar = (o6d) obj;
                bnc bncVar = o6dVar.a;
                if (i == -1) {
                    if (bncVar.c0()) {
                        bncVar.f0();
                        o6dVar.n();
                    }
                    o6dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (o6dVar.L) {
                        o6dVar.L = false;
                        bncVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && bncVar.c0()) {
                    o6dVar.L = true;
                    bncVar.f0();
                    o6dVar.n();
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
