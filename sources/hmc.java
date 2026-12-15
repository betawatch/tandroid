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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hmc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hmc(int i, qmc[] qmcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = qmcVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        zxc zxcVar;
        CharSequence text;
        byte b = this.a;
        byte b2 = 5;
        Object[] objArr = 0;
        byte b3 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (qmc[]) obj);
                break;
            case 1:
                ((usc) obj).w.D0(i);
                break;
            case 2:
                ouc oucVar = (ouc) obj;
                oucVar.G.setSignalBarCount(i);
                ywc ywcVar = oucVar.w;
                if (i <= 1) {
                    if (ywcVar.W != 3) {
                        ywcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(ywcVar.I, ov7.d4);
                        ywcVar.P = ofInt;
                        ofInt.addUpdateListener(new wwc(ywcVar, (byte) 2));
                        ywcVar.P.setDuration(500L);
                        ywcVar.P.start();
                    }
                    oucVar.G.c(true);
                    break;
                } else {
                    if (ywcVar.W != 2) {
                        ywcVar.W = 2;
                        ywcVar.c();
                        ValueAnimator valueAnimator = ywcVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            ywcVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(ywcVar.I, 0);
                        ywcVar.P = ofInt2;
                        ofInt2.addUpdateListener(new wwc(ywcVar, (byte) 0));
                        ywcVar.P.setDuration(500L);
                        ywcVar.P.start();
                    }
                    oucVar.G.c(false);
                    break;
                }
            case 3:
                zxc zxcVar2 = (zxc) obj;
                wxc wxcVar = zxcVar2.a;
                if (zxcVar2.s0) {
                    if (i == 0) {
                        String trim = wxcVar.n.trim();
                        if (!trim.isEmpty()) {
                            zf4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = wxcVar.b;
                            wxcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i2 = ChatActivityEnterView.U7;
                            chatActivityEnterView.K2(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = wxcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            zf4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = wxcVar.b;
                            wxcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i3 = ChatActivityEnterView.U7;
                            chatActivityEnterView2.K2(trim2, new uw1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = wxcVar.b;
                                if (wxcVar.c == 2) {
                                    cVar3.e();
                                    gw1 gw1Var = cVar3.a.E3;
                                    if (gw1Var != null) {
                                        gw1Var.presentFragment(new iya());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = zxcVar2.i1;
                                float f = rectF.left;
                                float f2 = rectF.top;
                                float f3 = zxcVar2.m1;
                                new RectF(f, f2 + f3, rectF.right, rectF.bottom + f3);
                                if (!wxcVar.n.trim().isEmpty() && (zxcVar = wxcVar.h) != null) {
                                    c cVar4 = wxcVar.b;
                                    pxc pxcVar = new pxc(wxcVar, b3);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF2 = new RectF();
                                        zxcVar.l(rectF2);
                                        xxc xxcVar = new xxc(zxcVar, zxcVar.getContext(), b3);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + zxcVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + zxcVar.getTop());
                                        xxcVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(xxcVar, layoutParams);
                                        xxcVar.post(new sg7((Object) cVar4, (Object) xxcVar, (Object) new vv9((Object) zxcVar, (byte) 20), (Object) pxcVar, (Object) zxcVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (wxcVar.h != null && wxcVar.c == 2) {
                            String[] Q = DictationAsr.Q();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(fi6.M0(2131744896, null));
                            boolean A = DictationAsr.A();
                            int i4 = A ? 0 : -1;
                            for (int i5 = 0; i5 < Q.length; i5++) {
                                arrayList.add(xp3.t(Q[i5]));
                                if (!A && i4 < 0 && DictationAsr.E(Q[i5])) {
                                    i4 = i5 + 1;
                                }
                            }
                            rxc rxcVar = new rxc(wxcVar, Q, b3);
                            c cVar5 = wxcVar.b;
                            zxc zxcVar3 = wxcVar.h;
                            ArrayList x = wxc.x(Q, A, rxcVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(zxcVar3.T);
                                if (!rectF3.isEmpty()) {
                                    xxc xxcVar2 = new xxc(zxcVar3, zxcVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + zxcVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + zxcVar3.getTop());
                                    xxcVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(xxcVar2, layoutParams2);
                                    xxcVar2.post(new pu(cVar5, xxcVar2, new pv2(zxcVar3), arrayList, x, i4, rxcVar));
                                    break;
                                }
                            }
                        }
                    } else if (wxcVar.c == 3 && wxcVar.h != null && wxcVar.H != null) {
                        zf4.b("VoiceLive: review: back to the text before the style");
                        wxcVar.n = wxcVar.H;
                        wxcVar.H = null;
                        wxcVar.h.setStyleIcon(null);
                        wxcVar.h.setStyleLabel(null);
                        wxcVar.h.r(wxcVar.n);
                        break;
                    }
                }
                break;
            case 4:
                b1d b1dVar = (b1d) obj;
                bm.f3(new g3c(b1dVar, i, b1d.k(b1dVar.R, i), b2));
                break;
            case 5:
                f2d f2dVar = (f2d) obj;
                if (f2dVar.r && !f2dVar.y && i == f2dVar.l0) {
                    f2dVar.postDelayed(f2dVar.m0, 500L);
                    break;
                }
                break;
            case 6:
                h3d h3dVar = (h3d) obj;
                ArrayList arrayList2 = h3dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) h3dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i6 = 0; i < arrayList2.size() && i6 < split.length; i6++) {
                            ((m5d) arrayList2.get(i)).setText(split[i6]);
                            i++;
                        }
                        h3dVar.e0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                r4d r4dVar = (r4d) obj;
                if (!r4dVar.r && i == r4dVar.K) {
                    r4dVar.M = false;
                    r4dVar.a.h3.O(true);
                    break;
                }
                break;
            case 8:
                b9d b9dVar = (b9d) obj;
                mpc mpcVar = b9dVar.a;
                if (i == -1) {
                    if (mpcVar.c0()) {
                        mpcVar.f0();
                        b9dVar.n();
                    }
                    b9dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (b9dVar.L) {
                        b9dVar.L = false;
                        mpcVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && mpcVar.c0()) {
                    b9dVar.L = true;
                    mpcVar.f0();
                    b9dVar.n();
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

    public /* synthetic */ hmc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
