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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class byc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ byc(int i, kyc[] kycVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = kycVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        hbd hbdVar;
        CharSequence text;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (kyc[]) obj);
                break;
            case 1:
                ((y5d) obj).w.E0(i);
                break;
            case 2:
                r7d r7dVar = (r7d) obj;
                r7dVar.J.setSignalBarCount(i);
                gad gadVar = r7dVar.w;
                if (i <= 1) {
                    if (gadVar.c0 != 3) {
                        gadVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(gadVar.L, j38.d4);
                        gadVar.S = ofInt;
                        ofInt.addUpdateListener(new ead(gadVar, (byte) 2));
                        gadVar.S.setDuration(500L);
                        gadVar.S.start();
                    }
                    r7dVar.J.c(true);
                    break;
                } else {
                    if (gadVar.c0 != 2) {
                        gadVar.c0 = 2;
                        gadVar.c();
                        ValueAnimator valueAnimator = gadVar.S;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            gadVar.S.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(gadVar.L, 0);
                        gadVar.S = ofInt2;
                        ofInt2.addUpdateListener(new ead(gadVar, (byte) 0));
                        gadVar.S.setDuration(500L);
                        gadVar.S.start();
                    }
                    r7dVar.J.c(false);
                    break;
                }
            case 3:
                hbd hbdVar2 = (hbd) obj;
                ebd ebdVar = hbdVar2.a;
                if (hbdVar2.v0) {
                    if (i == 0) {
                        String trim = ebdVar.n.trim();
                        if (!trim.isEmpty()) {
                            tk4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = ebdVar.b;
                            ebdVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.p3(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = ebdVar.n.trim();
                        if (!trim2.isEmpty()) {
                            tk4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = ebdVar.b;
                            ebdVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.p3(trim2, new my1(chatActivityEnterView2, (byte) 24));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = ebdVar.b;
                                if (ebdVar.c == 2) {
                                    cVar3.e();
                                    yx1 yx1Var = cVar3.a.H3;
                                    if (yx1Var != null) {
                                        yx1Var.presentFragment(new g8b());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = hbdVar2.l1;
                                float f3 = rectF.left;
                                float f4 = rectF.top;
                                float f5 = hbdVar2.p1;
                                new RectF(f3, f4 + f5, rectF.right, rectF.bottom + f5);
                                if (!ebdVar.n.trim().isEmpty() && (hbdVar = ebdVar.h) != null) {
                                    c cVar4 = ebdVar.b;
                                    xad xadVar = new xad(ebdVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.H3 != null) {
                                        RectF rectF2 = new RectF();
                                        hbdVar.l(rectF2);
                                        fbd fbdVar = new fbd(hbdVar, hbdVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + hbdVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + hbdVar.getTop());
                                        fbdVar.setAlpha(0.0f);
                                        chatActivityEnterView3.e2.addView(fbdVar, layoutParams);
                                        fbdVar.post(new fo7((Object) cVar4, (Object) fbdVar, (Object) new n4a((Object) hbdVar, (byte) 20), (Object) xadVar, (Object) hbdVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (ebdVar.h != null && ebdVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(xo6.M0(2131744786, null));
                            boolean M = DictationAsr.M();
                            int i2 = M ? 0 : -1;
                            for (int i3 = 0; i3 < c0.length; i3++) {
                                arrayList.add(ut3.t(c0[i3]));
                                if (!M && i2 < 0 && DictationAsr.Q(c0[i3])) {
                                    i2 = i3 + 1;
                                }
                            }
                            yad yadVar = new yad(ebdVar, c0, b2);
                            c cVar5 = ebdVar.b;
                            hbd hbdVar3 = ebdVar.h;
                            ArrayList z = ebd.z(c0, M, yadVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(hbdVar3.W);
                                if (!rectF3.isEmpty()) {
                                    fbd fbdVar2 = new fbd(hbdVar3, hbdVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + hbdVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + hbdVar3.getTop());
                                    fbdVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.e2.addView(fbdVar2, layoutParams2);
                                    fbdVar2.post(new rv(cVar5, fbdVar2, new qb5(hbdVar3), arrayList, z, i2, yadVar));
                                    break;
                                }
                            }
                        }
                    } else if (ebdVar.c == 3 && ebdVar.h != null && ebdVar.N != null) {
                        tk4.b("VoiceLive: review: back to the text before the style");
                        ebdVar.n = ebdVar.N;
                        ebdVar.N = null;
                        ebdVar.h.setStyleIcon(null);
                        ebdVar.h.setStyleLabel(null);
                        ebdVar.h.r(ebdVar.n);
                        break;
                    }
                }
                break;
            case 4:
                ked kedVar = (ked) obj;
                cn.g3(new fec((Object) kedVar, i, (Object) ked.k(kedVar.R, i), (byte) 7));
                break;
            case 5:
                ofd ofdVar = (ofd) obj;
                if (ofdVar.r && !ofdVar.y && i == ofdVar.o0) {
                    ofdVar.postDelayed(ofdVar.p0, 500L);
                    break;
                }
                break;
            case 6:
                pgd pgdVar = (pgd) obj;
                ArrayList arrayList2 = pgdVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) pgdVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i4 = 0; i < arrayList2.size() && i4 < split.length; i4++) {
                            ((wid) arrayList2.get(i)).setText(split[i4]);
                            i++;
                        }
                        pgdVar.k0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                cid cidVar = (cid) obj;
                if (!cidVar.r && i == cidVar.N) {
                    cidVar.P = false;
                    cidVar.a.j3.O(true);
                    break;
                }
                break;
            case 8:
                kmd kmdVar = (kmd) obj;
                m2d m2dVar = kmdVar.a;
                if (i == -1) {
                    if (m2dVar.c0()) {
                        m2dVar.f0();
                        kmdVar.n();
                    }
                    kmdVar.N = false;
                    break;
                } else if (i == 1) {
                    if (kmdVar.O) {
                        kmdVar.O = false;
                        m2dVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && m2dVar.c0()) {
                    kmdVar.O = true;
                    m2dVar.f0();
                    kmdVar.n();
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

    public /* synthetic */ byc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
