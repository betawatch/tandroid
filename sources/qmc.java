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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qmc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qmc(int i, zmc[] zmcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = zmcVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        kyc kycVar;
        CharSequence text;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (zmc[]) obj);
                break;
            case 1:
                ((etc) obj).w.D0(i);
                break;
            case 2:
                yuc yucVar = (yuc) obj;
                yucVar.G.setSignalBarCount(i);
                jxc jxcVar = yucVar.w;
                if (i <= 1) {
                    if (jxcVar.W != 3) {
                        jxcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(jxcVar.I, sv7.d4);
                        jxcVar.P = ofInt;
                        ofInt.addUpdateListener(new hxc(jxcVar, (byte) 2));
                        jxcVar.P.setDuration(500L);
                        jxcVar.P.start();
                    }
                    yucVar.G.c(true);
                    break;
                } else {
                    if (jxcVar.W != 2) {
                        jxcVar.W = 2;
                        jxcVar.c();
                        ValueAnimator valueAnimator = jxcVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            jxcVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(jxcVar.I, 0);
                        jxcVar.P = ofInt2;
                        ofInt2.addUpdateListener(new hxc(jxcVar, (byte) 0));
                        jxcVar.P.setDuration(500L);
                        jxcVar.P.start();
                    }
                    yucVar.G.c(false);
                    break;
                }
            case 3:
                kyc kycVar2 = (kyc) obj;
                hyc hycVar = kycVar2.a;
                if (kycVar2.s0) {
                    if (i == 0) {
                        String trim = hycVar.n.trim();
                        if (!trim.isEmpty()) {
                            cg4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = hycVar.b;
                            hycVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i2 = ChatActivityEnterView.U7;
                            chatActivityEnterView.K2(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = hycVar.n.trim();
                        if (!trim2.isEmpty()) {
                            cg4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = hycVar.b;
                            hycVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i3 = ChatActivityEnterView.U7;
                            chatActivityEnterView2.K2(trim2, new vw1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = hycVar.b;
                                if (hycVar.c == 2) {
                                    cVar3.e();
                                    gw1 gw1Var = cVar3.a.E3;
                                    if (gw1Var != null) {
                                        gw1Var.presentFragment(new mya());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = kycVar2.i1;
                                float f = rectF.left;
                                float f2 = rectF.top;
                                float f3 = kycVar2.m1;
                                new RectF(f, f2 + f3, rectF.right, rectF.bottom + f3);
                                if (!hycVar.n.trim().isEmpty() && (kycVar = hycVar.h) != null) {
                                    c cVar4 = hycVar.b;
                                    ayc aycVar = new ayc(hycVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF2 = new RectF();
                                        kycVar.l(rectF2);
                                        iyc iycVar = new iyc(kycVar, kycVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + kycVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + kycVar.getTop());
                                        iycVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(iycVar, layoutParams);
                                        iycVar.post(new wg7((Object) cVar4, (Object) iycVar, (Object) new zv9((Object) kycVar, (byte) 20), (Object) aycVar, (Object) kycVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (hycVar.h != null && hycVar.c == 2) {
                            String[] S = DictationAsr.S();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ii6.M0(2131744896, null));
                            boolean C = DictationAsr.C();
                            int i4 = C ? 0 : -1;
                            for (int i5 = 0; i5 < S.length; i5++) {
                                arrayList.add(zp3.t(S[i5]));
                                if (!C && i4 < 0 && DictationAsr.G(S[i5])) {
                                    i4 = i5 + 1;
                                }
                            }
                            byc bycVar = new byc(hycVar, S, b2);
                            c cVar5 = hycVar.b;
                            kyc kycVar3 = hycVar.h;
                            ArrayList z = hyc.z(S, C, bycVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(kycVar3.T);
                                if (!rectF3.isEmpty()) {
                                    iyc iycVar2 = new iyc(kycVar3, kycVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + kycVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + kycVar3.getTop());
                                    iycVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(iycVar2, layoutParams2);
                                    iycVar2.post(new pu(cVar5, iycVar2, new pv2(kycVar3), arrayList, z, i4, bycVar));
                                    break;
                                }
                            }
                        }
                    } else if (hycVar.c == 3 && hycVar.h != null && hycVar.K != null) {
                        cg4.b("VoiceLive: review: back to the text before the style");
                        hycVar.n = hycVar.K;
                        hycVar.K = null;
                        hycVar.h.setStyleIcon(null);
                        hycVar.h.setStyleLabel(null);
                        hycVar.h.r(hycVar.n);
                        break;
                    }
                }
                break;
            case 4:
                m1d m1dVar = (m1d) obj;
                bm.f3(new m2c((Object) m1dVar, i, (Object) m1d.k(m1dVar.R, i), (byte) 6));
                break;
            case 5:
                q2d q2dVar = (q2d) obj;
                if (q2dVar.r && !q2dVar.y && i == q2dVar.l0) {
                    q2dVar.postDelayed(q2dVar.m0, 500L);
                    break;
                }
                break;
            case 6:
                t3d t3dVar = (t3d) obj;
                ArrayList arrayList2 = t3dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) t3dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i6 = 0; i < arrayList2.size() && i6 < split.length; i6++) {
                            ((y5d) arrayList2.get(i)).setText(split[i6]);
                            i++;
                        }
                        t3dVar.e0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                d5d d5dVar = (d5d) obj;
                if (!d5dVar.r && i == d5dVar.K) {
                    d5dVar.M = false;
                    d5dVar.a.h3.O(true);
                    break;
                }
                break;
            case 8:
                m9d m9dVar = (m9d) obj;
                vpc vpcVar = m9dVar.a;
                if (i == -1) {
                    if (vpcVar.c0()) {
                        vpcVar.f0();
                        m9dVar.n();
                    }
                    m9dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (m9dVar.L) {
                        m9dVar.L = false;
                        vpcVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && vpcVar.c0()) {
                    m9dVar.L = true;
                    vpcVar.f0();
                    m9dVar.n();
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

    public /* synthetic */ qmc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
