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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tmc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tmc(int i, cnc[] cncVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = cncVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        myc mycVar;
        CharSequence text;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (cnc[]) obj);
                break;
            case 1:
                ((gtc) obj).w.D0(i);
                break;
            case 2:
                avc avcVar = (avc) obj;
                avcVar.G.setSignalBarCount(i);
                lxc lxcVar = avcVar.w;
                if (i <= 1) {
                    if (lxcVar.W != 3) {
                        lxcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(lxcVar.I, uv7.d4);
                        lxcVar.P = ofInt;
                        ofInt.addUpdateListener(new jxc(lxcVar, (byte) 2));
                        lxcVar.P.setDuration(500L);
                        lxcVar.P.start();
                    }
                    avcVar.G.c(true);
                    break;
                } else {
                    if (lxcVar.W != 2) {
                        lxcVar.W = 2;
                        lxcVar.c();
                        ValueAnimator valueAnimator = lxcVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            lxcVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(lxcVar.I, 0);
                        lxcVar.P = ofInt2;
                        ofInt2.addUpdateListener(new jxc(lxcVar, (byte) 0));
                        lxcVar.P.setDuration(500L);
                        lxcVar.P.start();
                    }
                    avcVar.G.c(false);
                    break;
                }
            case 3:
                myc mycVar2 = (myc) obj;
                jyc jycVar = mycVar2.a;
                if (mycVar2.s0) {
                    if (i == 0) {
                        String trim = jycVar.n.trim();
                        if (!trim.isEmpty()) {
                            cg4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = jycVar.b;
                            jycVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i2 = ChatActivityEnterView.U7;
                            chatActivityEnterView.K2(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = jycVar.n.trim();
                        if (!trim2.isEmpty()) {
                            cg4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = jycVar.b;
                            jycVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i3 = ChatActivityEnterView.U7;
                            chatActivityEnterView2.K2(trim2, new vw1(chatActivityEnterView2, (byte) 21));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = jycVar.b;
                                if (jycVar.c == 2) {
                                    cVar3.e();
                                    gw1 gw1Var = cVar3.a.E3;
                                    if (gw1Var != null) {
                                        gw1Var.presentFragment(new oya());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = mycVar2.i1;
                                float f = rectF.left;
                                float f2 = rectF.top;
                                float f3 = mycVar2.m1;
                                new RectF(f, f2 + f3, rectF.right, rectF.bottom + f3);
                                if (!jycVar.n.trim().isEmpty() && (mycVar = jycVar.h) != null) {
                                    c cVar4 = jycVar.b;
                                    cyc cycVar = new cyc(jycVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.E3 != null) {
                                        RectF rectF2 = new RectF();
                                        mycVar.l(rectF2);
                                        kyc kycVar = new kyc(mycVar, mycVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + mycVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + mycVar.getTop());
                                        kycVar.setAlpha(0.0f);
                                        chatActivityEnterView3.b2.addView(kycVar, layoutParams);
                                        kycVar.post(new yg7((Object) cVar4, (Object) kycVar, (Object) new bw9((Object) mycVar, (byte) 20), (Object) cycVar, (Object) mycVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (jycVar.h != null && jycVar.c == 2) {
                            String[] S = DictationAsr.S();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(ki6.M0(2131744896, null));
                            boolean C = DictationAsr.C();
                            int i4 = C ? 0 : -1;
                            for (int i5 = 0; i5 < S.length; i5++) {
                                arrayList.add(zp3.t(S[i5]));
                                if (!C && i4 < 0 && DictationAsr.G(S[i5])) {
                                    i4 = i5 + 1;
                                }
                            }
                            dyc dycVar = new dyc(jycVar, S, b2);
                            c cVar5 = jycVar.b;
                            myc mycVar3 = jycVar.h;
                            ArrayList z = jyc.z(S, C, dycVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(mycVar3.T);
                                if (!rectF3.isEmpty()) {
                                    kyc kycVar2 = new kyc(mycVar3, mycVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + mycVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + mycVar3.getTop());
                                    kycVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.b2.addView(kycVar2, layoutParams2);
                                    kycVar2.post(new pu(cVar5, kycVar2, new pv2(mycVar3), arrayList, z, i4, dycVar));
                                    break;
                                }
                            }
                        }
                    } else if (jycVar.c == 3 && jycVar.h != null && jycVar.K != null) {
                        cg4.b("VoiceLive: review: back to the text before the style");
                        jycVar.n = jycVar.K;
                        jycVar.K = null;
                        jycVar.h.setStyleIcon(null);
                        jycVar.h.setStyleLabel(null);
                        jycVar.h.r(jycVar.n);
                        break;
                    }
                }
                break;
            case 4:
                o1d o1dVar = (o1d) obj;
                bm.f3(new o2c((Object) o1dVar, i, (Object) o1d.k(o1dVar.R, i), (byte) 6));
                break;
            case 5:
                t2d t2dVar = (t2d) obj;
                if (t2dVar.r && !t2dVar.y && i == t2dVar.l0) {
                    t2dVar.postDelayed(t2dVar.m0, 500L);
                    break;
                }
                break;
            case 6:
                v3d v3dVar = (v3d) obj;
                ArrayList arrayList2 = v3dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) v3dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i6 = 0; i < arrayList2.size() && i6 < split.length; i6++) {
                            ((a6d) arrayList2.get(i)).setText(split[i6]);
                            i++;
                        }
                        v3dVar.e0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                f5d f5dVar = (f5d) obj;
                if (!f5dVar.r && i == f5dVar.K) {
                    f5dVar.M = false;
                    f5dVar.a.h3.O(true);
                    break;
                }
                break;
            case 8:
                o9d o9dVar = (o9d) obj;
                xpc xpcVar = o9dVar.a;
                if (i == -1) {
                    if (xpcVar.c0()) {
                        xpcVar.f0();
                        o9dVar.n();
                    }
                    o9dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (o9dVar.L) {
                        o9dVar.L = false;
                        xpcVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && xpcVar.c0()) {
                    o9dVar.L = true;
                    xpcVar.f0();
                    o9dVar.n();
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

    public /* synthetic */ tmc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
