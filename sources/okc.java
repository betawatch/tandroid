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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class okc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ okc(int i, xkc[] xkcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = xkcVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        gwc gwcVar;
        CharSequence text;
        byte b = this.a;
        byte b2 = 5;
        Object[] objArr = 0;
        byte b3 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (xkc[]) obj);
                break;
            case 1:
                ((brc) obj).w.C0(i);
                break;
            case 2:
                vsc vscVar = (vsc) obj;
                vscVar.G.setSignalBarCount(i);
                evc evcVar = vscVar.w;
                if (i <= 1) {
                    if (evcVar.W != 3) {
                        evcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(evcVar.I, ru7.d4);
                        evcVar.P = ofInt;
                        ofInt.addUpdateListener(new cvc(evcVar, (byte) 2));
                        evcVar.P.setDuration(500L);
                        evcVar.P.start();
                    }
                    vscVar.G.c(true);
                    break;
                } else {
                    if (evcVar.W != 2) {
                        evcVar.W = 2;
                        evcVar.c();
                        ValueAnimator valueAnimator = evcVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            evcVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(evcVar.I, 0);
                        evcVar.P = ofInt2;
                        ofInt2.addUpdateListener(new cvc(evcVar, (byte) 0));
                        evcVar.P.setDuration(500L);
                        evcVar.P.start();
                    }
                    vscVar.G.c(false);
                    break;
                }
            case 3:
                gwc gwcVar2 = (gwc) obj;
                dwc dwcVar = gwcVar2.a;
                if (gwcVar2.s0) {
                    if (i == 0) {
                        String trim = dwcVar.n.trim();
                        if (!trim.isEmpty()) {
                            lf4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = dwcVar.b;
                            dwcVar.i("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i2 = ChatActivityEnterView.W7;
                            chatActivityEnterView.L2(trim, null);
                            break;
                        }
                    } else {
                        byte b4 = 21;
                        if (i == 1) {
                            String trim2 = dwcVar.n.trim();
                            if (!trim2.isEmpty()) {
                                lf4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                                c cVar2 = dwcVar.b;
                                dwcVar.i("send", true);
                                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                                int i3 = ChatActivityEnterView.W7;
                                chatActivityEnterView2.L2(trim2, new uw1(chatActivityEnterView2, b4));
                                break;
                            }
                        } else if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    c cVar3 = dwcVar.b;
                                    if (dwcVar.c == 2) {
                                        cVar3.e();
                                        hw1 hw1Var = cVar3.a.E3;
                                        if (hw1Var != null) {
                                            hw1Var.presentFragment(new zwa());
                                            break;
                                        }
                                    }
                                } else {
                                    RectF rectF = gwcVar2.i1;
                                    float f = rectF.left;
                                    float f2 = rectF.top;
                                    float f3 = gwcVar2.m1;
                                    new RectF(f, f2 + f3, rectF.right, rectF.bottom + f3);
                                    if (!dwcVar.n.trim().isEmpty() && (gwcVar = dwcVar.h) != null) {
                                        c cVar4 = dwcVar.b;
                                        wvc wvcVar = new wvc(dwcVar, b3);
                                        ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                        if (chatActivityEnterView3.E3 != null) {
                                            RectF rectF2 = new RectF();
                                            gwcVar.l(rectF2);
                                            ewc ewcVar = new ewc(gwcVar, gwcVar.getContext(), b3);
                                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                            layoutParams.gravity = 51;
                                            layoutParams.leftMargin = (int) (rectF2.left + gwcVar.getLeft());
                                            layoutParams.topMargin = (int) (rectF2.top + gwcVar.getTop());
                                            ewcVar.setAlpha(0.0f);
                                            chatActivityEnterView3.b2.addView(ewcVar, layoutParams);
                                            ewcVar.post(new vf7((Object) cVar4, (Object) ewcVar, (Object) new ou9(gwcVar, b4), (Object) wvcVar, (Object) gwcVar, (byte) 21));
                                            break;
                                        }
                                    }
                                }
                            } else if (dwcVar.h != null && dwcVar.c == 2) {
                                String[] P = DictationAsr.P();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(jh6.M0(2131744912, null));
                                boolean A = DictationAsr.A();
                                int i4 = A ? 0 : -1;
                                for (int i5 = 0; i5 < P.length; i5++) {
                                    arrayList.add(kp3.t(P[i5]));
                                    if (!A && i4 < 0 && DictationAsr.E(P[i5])) {
                                        i4 = i5 + 1;
                                    }
                                }
                                yvc yvcVar = new yvc(dwcVar, P, b3);
                                c cVar5 = dwcVar.b;
                                gwc gwcVar3 = dwcVar.h;
                                ArrayList w = dwc.w(P, A, yvcVar);
                                ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                                if (chatActivityEnterView4.E3 != null) {
                                    RectF rectF3 = new RectF();
                                    rectF3.set(gwcVar3.T);
                                    if (!rectF3.isEmpty()) {
                                        ewc ewcVar2 = new ewc(gwcVar3, gwcVar3.getContext(), objArr == true ? 1 : 0);
                                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                        layoutParams2.gravity = 51;
                                        layoutParams2.leftMargin = (int) (rectF3.left + gwcVar3.getLeft());
                                        layoutParams2.topMargin = (int) (rectF3.top + gwcVar3.getTop());
                                        ewcVar2.setAlpha(0.0f);
                                        chatActivityEnterView4.b2.addView(ewcVar2, layoutParams2);
                                        ewcVar2.post(new ou(cVar5, ewcVar2, new a55(gwcVar3), arrayList, w, i4, yvcVar));
                                        break;
                                    }
                                }
                            }
                        } else if (dwcVar.c == 3 && dwcVar.h != null && dwcVar.H != null) {
                            lf4.b("VoiceLive: review: back to the text before the style");
                            dwcVar.n = dwcVar.H;
                            dwcVar.H = null;
                            dwcVar.h.setStyleIcon(null);
                            dwcVar.h.setStyleLabel(null);
                            dwcVar.h.r(dwcVar.n);
                            break;
                        }
                    }
                }
                break;
            case 4:
                jzc jzcVar = (jzc) obj;
                am.f3(new o1c(jzcVar, i, jzc.k(jzcVar.R, i), b2));
                break;
            case 5:
                m0d m0dVar = (m0d) obj;
                if (m0dVar.r && !m0dVar.y && i == m0dVar.l0) {
                    m0dVar.postDelayed(m0dVar.m0, 500L);
                    break;
                }
                break;
            case 6:
                n1d n1dVar = (n1d) obj;
                ArrayList arrayList2 = n1dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) n1dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i6 = 0; i < arrayList2.size() && i6 < split.length; i6++) {
                            ((t3d) arrayList2.get(i)).setText(split[i6]);
                            i++;
                        }
                        n1dVar.e0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                x2d x2dVar = (x2d) obj;
                if (!x2dVar.r && i == x2dVar.K) {
                    x2dVar.M = false;
                    x2dVar.a.h3.O(true);
                    break;
                }
                break;
            case 8:
                g7d g7dVar = (g7d) obj;
                tnc tncVar = g7dVar.a;
                if (i == -1) {
                    if (tncVar.c0()) {
                        tncVar.f0();
                        g7dVar.n();
                    }
                    g7dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (g7dVar.L) {
                        g7dVar.L = false;
                        tncVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && tncVar.c0()) {
                    g7dVar.L = true;
                    tncVar.f0();
                    g7dVar.n();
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

    public /* synthetic */ okc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
