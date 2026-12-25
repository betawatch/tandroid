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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class twc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ twc(int i, cxc[] cxcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = cxcVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        x9d x9dVar;
        CharSequence text;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (cxc[]) obj);
                break;
            case 1:
                ((n4d) obj).w.E0(i);
                break;
            case 2:
                h6d h6dVar = (h6d) obj;
                h6dVar.J.setSignalBarCount(i);
                u8d u8dVar = h6dVar.w;
                if (i <= 1) {
                    if (u8dVar.c0 != 3) {
                        u8dVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(u8dVar.L, v28.d4);
                        u8dVar.S = ofInt;
                        ofInt.addUpdateListener(new s8d(u8dVar, (byte) 2));
                        u8dVar.S.setDuration(500L);
                        u8dVar.S.start();
                    }
                    h6dVar.J.c(true);
                    break;
                } else {
                    if (u8dVar.c0 != 2) {
                        u8dVar.c0 = 2;
                        u8dVar.c();
                        ValueAnimator valueAnimator = u8dVar.S;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            u8dVar.S.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(u8dVar.L, 0);
                        u8dVar.S = ofInt2;
                        ofInt2.addUpdateListener(new s8d(u8dVar, (byte) 0));
                        u8dVar.S.setDuration(500L);
                        u8dVar.S.start();
                    }
                    h6dVar.J.c(false);
                    break;
                }
            case 3:
                x9d x9dVar2 = (x9d) obj;
                u9d u9dVar = x9dVar2.a;
                if (x9dVar2.v0) {
                    if (i == 0) {
                        String trim = u9dVar.n.trim();
                        if (!trim.isEmpty()) {
                            rk4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = u9dVar.b;
                            u9dVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.q3(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = u9dVar.n.trim();
                        if (!trim2.isEmpty()) {
                            rk4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = u9dVar.b;
                            u9dVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.q3(trim2, new ky1(chatActivityEnterView2, (byte) 24));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = u9dVar.b;
                                if (u9dVar.c == 2) {
                                    cVar3.e();
                                    wx1 wx1Var = cVar3.a.H3;
                                    if (wx1Var != null) {
                                        wx1Var.presentFragment(new h7b());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = x9dVar2.l1;
                                float f3 = rectF.left;
                                float f4 = rectF.top;
                                float f5 = x9dVar2.p1;
                                new RectF(f3, f4 + f5, rectF.right, rectF.bottom + f5);
                                if (!u9dVar.n.trim().isEmpty() && (x9dVar = u9dVar.h) != null) {
                                    c cVar4 = u9dVar.b;
                                    m9d m9dVar = new m9d(u9dVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.H3 != null) {
                                        RectF rectF2 = new RectF();
                                        x9dVar.l(rectF2);
                                        v9d v9dVar = new v9d(x9dVar, x9dVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + x9dVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + x9dVar.getTop());
                                        v9dVar.setAlpha(0.0f);
                                        chatActivityEnterView3.e2.addView(v9dVar, layoutParams);
                                        v9dVar.post(new rn7((Object) cVar4, (Object) v9dVar, (Object) new m3a((Object) x9dVar, (byte) 20), (Object) m9dVar, (Object) x9dVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (u9dVar.h != null && u9dVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(uo6.M0(2131744789, null));
                            boolean M = DictationAsr.M();
                            int i2 = M ? 0 : -1;
                            for (int i3 = 0; i3 < c0.length; i3++) {
                                arrayList.add(st3.t(c0[i3]));
                                if (!M && i2 < 0 && DictationAsr.Q(c0[i3])) {
                                    i2 = i3 + 1;
                                }
                            }
                            n9d n9dVar = new n9d(u9dVar, c0, b2);
                            c cVar5 = u9dVar.b;
                            x9d x9dVar3 = u9dVar.h;
                            ArrayList z = u9d.z(c0, M, n9dVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(x9dVar3.W);
                                if (!rectF3.isEmpty()) {
                                    v9d v9dVar2 = new v9d(x9dVar3, x9dVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + x9dVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + x9dVar3.getTop());
                                    v9dVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.e2.addView(v9dVar2, layoutParams2);
                                    v9dVar2.post(new rv(cVar5, v9dVar2, new ob5(x9dVar3), arrayList, z, i2, n9dVar));
                                    break;
                                }
                            }
                        }
                    } else if (u9dVar.c == 3 && u9dVar.h != null && u9dVar.N != null) {
                        rk4.b("VoiceLive: review: back to the text before the style");
                        u9dVar.n = u9dVar.N;
                        u9dVar.N = null;
                        u9dVar.h.setStyleIcon(null);
                        u9dVar.h.setStyleLabel(null);
                        u9dVar.h.r(u9dVar.n);
                        break;
                    }
                }
                break;
            case 4:
                add addVar = (add) obj;
                cn.g3(new vcc((Object) addVar, i, (Object) add.k(addVar.R, i), (byte) 7));
                break;
            case 5:
                ded dedVar = (ded) obj;
                if (dedVar.r && !dedVar.y && i == dedVar.o0) {
                    dedVar.postDelayed(dedVar.p0, 500L);
                    break;
                }
                break;
            case 6:
                hfd hfdVar = (hfd) obj;
                ArrayList arrayList2 = hfdVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) hfdVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i4 = 0; i < arrayList2.size() && i4 < split.length; i4++) {
                            ((nhd) arrayList2.get(i)).setText(split[i4]);
                            i++;
                        }
                        hfdVar.k0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                tgd tgdVar = (tgd) obj;
                if (!tgdVar.r && i == tgdVar.N) {
                    tgdVar.P = false;
                    tgdVar.a.j3.O(true);
                    break;
                }
                break;
            case 8:
                bld bldVar = (bld) obj;
                a1d a1dVar = bldVar.a;
                if (i == -1) {
                    if (a1dVar.c0()) {
                        a1dVar.f0();
                        bldVar.n();
                    }
                    bldVar.N = false;
                    break;
                } else if (i == 1) {
                    if (bldVar.O) {
                        bldVar.O = false;
                        a1dVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && a1dVar.c0()) {
                    bldVar.O = true;
                    a1dVar.f0();
                    bldVar.n();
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

    public /* synthetic */ twc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
