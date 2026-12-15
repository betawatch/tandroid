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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class omc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ omc(int i, xmc[] xmcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = xmcVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        iyc iycVar;
        CharSequence text;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (xmc[]) obj);
                break;
            case 1:
                ((ctc) obj).w.D0(i);
                break;
            case 2:
                wuc wucVar = (wuc) obj;
                wucVar.G.setSignalBarCount(i);
                gxc gxcVar = wucVar.w;
                if (i <= 1) {
                    if (gxcVar.W != 3) {
                        gxcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(gxcVar.I, rv7.d4);
                        gxcVar.P = ofInt;
                        ofInt.addUpdateListener(new exc(gxcVar, (byte) 2));
                        gxcVar.P.setDuration(500L);
                        gxcVar.P.start();
                    }
                    wucVar.G.c(true);
                    break;
                } else {
                    if (gxcVar.W != 2) {
                        gxcVar.W = 2;
                        gxcVar.c();
                        ValueAnimator valueAnimator = gxcVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            gxcVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(gxcVar.I, 0);
                        gxcVar.P = ofInt2;
                        ofInt2.addUpdateListener(new exc(gxcVar, (byte) 0));
                        gxcVar.P.setDuration(500L);
                        gxcVar.P.start();
                    }
                    wucVar.G.c(false);
                    break;
                }
            case 3:
                iyc iycVar2 = (iyc) obj;
                fyc fycVar = iycVar2.a;
                if (iycVar2.s0) {
                    if (i == 0) {
                        String trim = fycVar.n.trim();
                        if (!trim.isEmpty()) {
                            bg4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = fycVar.b;
                            fycVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i2 = ChatActivityEnterView.U7;
                            chatActivityEnterView.K2(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = fycVar.n.trim();
                        if (!trim2.isEmpty()) {
                            bg4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = fycVar.b;
                            fycVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i3 = ChatActivityEnterView.U7;
                            chatActivityEnterView2.K2(trim2, new vw1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = fycVar.b;
                                if (fycVar.c == 2) {
                                    cVar3.e();
                                    gw1 gw1Var = cVar3.a.E3;
                                    if (gw1Var != null) {
                                        gw1Var.presentFragment(new lya());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = iycVar2.i1;
                                float f = rectF.left;
                                float f2 = rectF.top;
                                float f3 = iycVar2.m1;
                                new RectF(f, f2 + f3, rectF.right, rectF.bottom + f3);
                                if (!fycVar.n.trim().isEmpty() && (iycVar = fycVar.h) != null) {
                                    c cVar4 = fycVar.b;
                                    yxc yxcVar = new yxc(fycVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF2 = new RectF();
                                        iycVar.l(rectF2);
                                        gyc gycVar = new gyc(iycVar, iycVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + iycVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + iycVar.getTop());
                                        gycVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(gycVar, layoutParams);
                                        gycVar.post(new vg7((Object) cVar4, (Object) gycVar, (Object) new yv9((Object) iycVar, (byte) 20), (Object) yxcVar, (Object) iycVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (fycVar.h != null && fycVar.c == 2) {
                            String[] R = DictationAsr.R();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(hi6.M0(2131744896, null));
                            boolean B = DictationAsr.B();
                            int i4 = B ? 0 : -1;
                            for (int i5 = 0; i5 < R.length; i5++) {
                                arrayList.add(zp3.t(R[i5]));
                                if (!B && i4 < 0 && DictationAsr.F(R[i5])) {
                                    i4 = i5 + 1;
                                }
                            }
                            zxc zxcVar = new zxc(fycVar, R, b2);
                            c cVar5 = fycVar.b;
                            iyc iycVar3 = fycVar.h;
                            ArrayList z = fyc.z(R, B, zxcVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(iycVar3.T);
                                if (!rectF3.isEmpty()) {
                                    gyc gycVar2 = new gyc(iycVar3, iycVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + iycVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + iycVar3.getTop());
                                    gycVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(gycVar2, layoutParams2);
                                    gycVar2.post(new pu(cVar5, gycVar2, new pv2(iycVar3), arrayList, z, i4, zxcVar));
                                    break;
                                }
                            }
                        }
                    } else if (fycVar.c == 3 && fycVar.h != null && fycVar.K != null) {
                        bg4.b("VoiceLive: review: back to the text before the style");
                        fycVar.n = fycVar.K;
                        fycVar.K = null;
                        fycVar.h.setStyleIcon(null);
                        fycVar.h.setStyleLabel(null);
                        fycVar.h.r(fycVar.n);
                        break;
                    }
                }
                break;
            case 4:
                k1d k1dVar = (k1d) obj;
                bm.f3(new k2c((Object) k1dVar, i, (Object) k1d.k(k1dVar.R, i), (byte) 6));
                break;
            case 5:
                o2d o2dVar = (o2d) obj;
                if (o2dVar.r && !o2dVar.y && i == o2dVar.l0) {
                    o2dVar.postDelayed(o2dVar.m0, 500L);
                    break;
                }
                break;
            case 6:
                r3d r3dVar = (r3d) obj;
                ArrayList arrayList2 = r3dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) r3dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i6 = 0; i < arrayList2.size() && i6 < split.length; i6++) {
                            ((w5d) arrayList2.get(i)).setText(split[i6]);
                            i++;
                        }
                        r3dVar.e0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                b5d b5dVar = (b5d) obj;
                if (!b5dVar.r && i == b5dVar.K) {
                    b5dVar.M = false;
                    b5dVar.a.h3.O(true);
                    break;
                }
                break;
            case 8:
                k9d k9dVar = (k9d) obj;
                tpc tpcVar = k9dVar.a;
                if (i == -1) {
                    if (tpcVar.c0()) {
                        tpcVar.f0();
                        k9dVar.n();
                    }
                    k9dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (k9dVar.L) {
                        k9dVar.L = false;
                        tpcVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && tpcVar.c0()) {
                    k9dVar.L = true;
                    tpcVar.f0();
                    k9dVar.n();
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

    public /* synthetic */ omc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
