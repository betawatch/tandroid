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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class o1f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o1f(int i, ubf[] ubfVarArr) {
        this.a = (byte) 3;
        this.b = i;
        this.c = ubfVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        vof vofVar;
        CharSequence text;
        byte b = this.a;
        byte b2 = 24;
        Object[] objArr = 0;
        byte b3 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                h2f h2fVar = (h2f) obj;
                if (i == h2fVar.R1) {
                    if (h2fVar.N1) {
                        h2fVar.dismiss();
                        break;
                    } else {
                        a2f a2fVar = h2fVar.v1.f;
                        String str = h2fVar.u1;
                        h2fVar.t1 = str;
                        a2fVar.setText(h2f.H0(str, null, null));
                        break;
                    }
                }
                break;
            case 1:
                r2f r2fVar = (r2f) obj;
                r2fVar.V0();
                r2fVar.a2 = i;
                h2f.P0(r2fVar.Z1);
                r2fVar.W0();
                break;
            case 2:
                a4f a4fVar = (a4f) obj;
                xa xaVar = a4fVar.a;
                if (xaVar != null) {
                    xaVar.k1(new oi(a4fVar, i, b2));
                    break;
                }
                break;
            case 3:
                Utilities.v(i + 1, (ubf[]) obj);
                break;
            case 4:
                ((pjf) obj).w.E0(i);
                break;
            case 5:
                jlf jlfVar = (jlf) obj;
                jlfVar.J.setSignalBarCount(i);
                tnf tnfVar = jlfVar.w;
                if (i <= 1) {
                    if (tnfVar.c0 != 3) {
                        tnfVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(tnfVar.L, ex7.d4);
                        tnfVar.S = ofInt;
                        ofInt.addUpdateListener(new rnf(tnfVar, (byte) 2));
                        tnfVar.S.setDuration(500L);
                        tnfVar.S.start();
                    }
                    jlfVar.J.c(true);
                    break;
                } else {
                    if (tnfVar.c0 != 2) {
                        tnfVar.c0 = 2;
                        tnfVar.c();
                        ValueAnimator valueAnimator = tnfVar.S;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            tnfVar.S.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(tnfVar.L, 0);
                        tnfVar.S = ofInt2;
                        ofInt2.addUpdateListener(new rnf(tnfVar, (byte) 0));
                        tnfVar.S.setDuration(500L);
                        tnfVar.S.start();
                    }
                    jlfVar.J.c(false);
                    break;
                }
            case 6:
                vof vofVar2 = (vof) obj;
                sof sofVar = vofVar2.a;
                if (vofVar2.v0) {
                    if (i == 0) {
                        String trim = sofVar.n.trim();
                        if (!trim.isEmpty()) {
                            ug4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = sofVar.b;
                            sofVar.f("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.p3(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = sofVar.n.trim();
                        if (!trim2.isEmpty()) {
                            ug4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = sofVar.b;
                            sofVar.f("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.p3(trim2, new lw1(chatActivityEnterView2, b2));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = sofVar.b;
                                if (sofVar.c == 2) {
                                    cVar3.e();
                                    yv1 yv1Var = cVar3.a.H3;
                                    if (yv1Var != null) {
                                        yv1Var.presentFragment(new sya());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = vofVar2.l1;
                                float f3 = rectF.left;
                                float f4 = rectF.top;
                                float f5 = vofVar2.p1;
                                new RectF(f3, f4 + f5, rectF.right, rectF.bottom + f5);
                                if (!sofVar.n.trim().isEmpty() && (vofVar = sofVar.h) != null) {
                                    c cVar4 = sofVar.b;
                                    kof kofVar = new kof(sofVar, b3);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.H3 != null) {
                                        RectF rectF2 = new RectF();
                                        vofVar.l(rectF2);
                                        tof tofVar = new tof(vofVar, vofVar.getContext(), b3);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + vofVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + vofVar.getTop());
                                        tofVar.setAlpha(0.0f);
                                        chatActivityEnterView3.e2.addView(tofVar, layoutParams);
                                        tofVar.post(new yh7((Object) cVar4, (Object) tofVar, (Object) new oag(vofVar), (Object) kofVar, (Object) vofVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (sofVar.h != null && sofVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(fj6.M0(2131744756, null));
                            boolean M = DictationAsr.M();
                            int i2 = M ? 0 : -1;
                            for (int i3 = 0; i3 < c0.length; i3++) {
                                arrayList.add(nq3.s(c0[i3]));
                                if (!M && i2 < 0 && DictationAsr.Q(c0[i3])) {
                                    i2 = i3 + 1;
                                }
                            }
                            lof lofVar = new lof(sofVar, c0, b3);
                            c cVar5 = sofVar.b;
                            vof vofVar3 = sofVar.h;
                            ArrayList x = sof.x(c0, M, lofVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(vofVar3.W);
                                if (!rectF3.isEmpty()) {
                                    tof tofVar2 = new tof(vofVar3, vofVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + vofVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + vofVar3.getTop());
                                    tofVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.e2.addView(tofVar2, layoutParams2);
                                    tofVar2.post(new bv(cVar5, tofVar2, new sw9((Object) vofVar3, (byte) 19), arrayList, x, i2, lofVar));
                                    break;
                                }
                            }
                        }
                    } else if (sofVar.c == 3 && sofVar.h != null && sofVar.N != null) {
                        ug4.b("VoiceLive: review: back to the text before the style");
                        sofVar.n = sofVar.N;
                        sofVar.N = null;
                        sofVar.h.setStyleIcon(null);
                        sofVar.h.setStyleLabel(null);
                        sofVar.h.r(sofVar.n);
                        break;
                    }
                }
                break;
            case 7:
                yrf yrfVar = (yrf) obj;
                nm.h3(new mre((Object) yrfVar, i, (Object) yrf.k(yrfVar.R, i), (byte) 8));
                break;
            case 8:
                btf btfVar = (btf) obj;
                if (btfVar.r && !btfVar.y && i == btfVar.o0) {
                    btfVar.postDelayed(btfVar.p0, 500L);
                    break;
                }
                break;
            case 9:
                euf eufVar = (euf) obj;
                ArrayList arrayList2 = eufVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) eufVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i4 = 0; i < arrayList2.size() && i4 < split.length; i4++) {
                            ((jwf) arrayList2.get(i)).setText(split[i4]);
                            i++;
                        }
                        eufVar.l0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 10:
                pvf pvfVar = (pvf) obj;
                if (!pvfVar.r && i == pvfVar.N) {
                    pvfVar.P = false;
                    pvfVar.a.j3.O(true);
                    break;
                }
                break;
            case 11:
                vzf vzfVar = (vzf) obj;
                yff yffVar = vzfVar.a;
                if (i == -1) {
                    if (yffVar.c0()) {
                        yffVar.f0();
                        vzfVar.n();
                    }
                    vzfVar.N = false;
                    break;
                } else if (i == 1) {
                    if (vzfVar.O) {
                        vzfVar.O = false;
                        yffVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && yffVar.c0()) {
                    vzfVar.O = true;
                    yffVar.f0();
                    vzfVar.n();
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

    public /* synthetic */ o1f(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
