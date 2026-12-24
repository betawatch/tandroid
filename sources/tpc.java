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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tpc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tpc(int i, cqc[] cqcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = cqcVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        t1d t1dVar;
        CharSequence text;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (cqc[]) obj);
                break;
            case 1:
                ((nwc) obj).w.E0(i);
                break;
            case 2:
                hyc hycVar = (hyc) obj;
                hycVar.G.setSignalBarCount(i);
                s0d s0dVar = hycVar.w;
                if (i <= 1) {
                    if (s0dVar.W != 3) {
                        s0dVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(s0dVar.I, xw7.d4);
                        s0dVar.P = ofInt;
                        ofInt.addUpdateListener(new q0d(s0dVar, (byte) 2));
                        s0dVar.P.setDuration(500L);
                        s0dVar.P.start();
                    }
                    hycVar.G.c(true);
                    break;
                } else {
                    if (s0dVar.W != 2) {
                        s0dVar.W = 2;
                        s0dVar.c();
                        ValueAnimator valueAnimator = s0dVar.P;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            s0dVar.P.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(s0dVar.I, 0);
                        s0dVar.P = ofInt2;
                        ofInt2.addUpdateListener(new q0d(s0dVar, (byte) 0));
                        s0dVar.P.setDuration(500L);
                        s0dVar.P.start();
                    }
                    hycVar.G.c(false);
                    break;
                }
            case 3:
                t1d t1dVar2 = (t1d) obj;
                q1d q1dVar = t1dVar2.a;
                if (t1dVar2.s0) {
                    if (i == 0) {
                        String trim = q1dVar.n.trim();
                        if (!trim.isEmpty()) {
                            zf4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = q1dVar.b;
                            q1dVar.l("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i2 = ChatActivityEnterView.V7;
                            chatActivityEnterView.L2(trim, null);
                            break;
                        }
                    } else {
                        byte b3 = 21;
                        if (i == 1) {
                            String trim2 = q1dVar.n.trim();
                            if (!trim2.isEmpty()) {
                                zf4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                                c cVar2 = q1dVar.b;
                                q1dVar.l("send", true);
                                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                                int i3 = ChatActivityEnterView.V7;
                                chatActivityEnterView2.L2(trim2, new ow1(chatActivityEnterView2, b3));
                                break;
                            }
                        } else if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    c cVar3 = q1dVar.b;
                                    if (q1dVar.c == 2) {
                                        cVar3.e();
                                        zv1 zv1Var = cVar3.a.E3;
                                        if (zv1Var != null) {
                                            zv1Var.presentFragment(new m0b());
                                            break;
                                        }
                                    }
                                } else {
                                    RectF rectF = t1dVar2.i1;
                                    float f = rectF.left;
                                    float f2 = rectF.top;
                                    float f3 = t1dVar2.m1;
                                    new RectF(f, f2 + f3, rectF.right, rectF.bottom + f3);
                                    if (!q1dVar.n.trim().isEmpty() && (t1dVar = q1dVar.h) != null) {
                                        c cVar4 = q1dVar.b;
                                        j1d j1dVar = new j1d(q1dVar, b2);
                                        ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                        if (chatActivityEnterView3.E3 != null) {
                                            RectF rectF2 = new RectF();
                                            t1dVar.l(rectF2);
                                            r1d r1dVar = new r1d(t1dVar, t1dVar.getContext(), b2);
                                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                            layoutParams.gravity = 51;
                                            layoutParams.leftMargin = (int) (rectF2.left + t1dVar.getLeft());
                                            layoutParams.topMargin = (int) (rectF2.top + t1dVar.getTop());
                                            r1dVar.setAlpha(0.0f);
                                            chatActivityEnterView3.b2.addView(r1dVar, layoutParams);
                                            r1dVar.post(new di7((Object) cVar4, (Object) r1dVar, (Object) new vx9(t1dVar, b3), (Object) j1dVar, (Object) t1dVar, (byte) 21));
                                            break;
                                        }
                                    }
                                }
                            } else if (q1dVar.h != null && q1dVar.c == 2) {
                                String[] c0 = DictationAsr.c0();
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(wi6.M0(2131744817, null));
                                boolean M = DictationAsr.M();
                                int i4 = M ? 0 : -1;
                                for (int i5 = 0; i5 < c0.length; i5++) {
                                    arrayList.add(cq3.t(c0[i5]));
                                    if (!M && i4 < 0 && DictationAsr.Q(c0[i5])) {
                                        i4 = i5 + 1;
                                    }
                                }
                                k1d k1dVar = new k1d(q1dVar, c0, b2);
                                c cVar5 = q1dVar.b;
                                t1d t1dVar3 = q1dVar.h;
                                ArrayList z = q1d.z(c0, M, k1dVar);
                                ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                                if (chatActivityEnterView4.E3 != null) {
                                    RectF rectF3 = new RectF();
                                    rectF3.set(t1dVar3.T);
                                    if (!rectF3.isEmpty()) {
                                        r1d r1dVar2 = new r1d(t1dVar3, t1dVar3.getContext(), objArr == true ? 1 : 0);
                                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                        layoutParams2.gravity = 51;
                                        layoutParams2.leftMargin = (int) (rectF3.left + t1dVar3.getLeft());
                                        layoutParams2.topMargin = (int) (rectF3.top + t1dVar3.getTop());
                                        r1dVar2.setAlpha(0.0f);
                                        chatActivityEnterView4.b2.addView(r1dVar2, layoutParams2);
                                        r1dVar2.post(new pu(cVar5, r1dVar2, new d65(t1dVar3), arrayList, z, i4, k1dVar));
                                        break;
                                    }
                                }
                            }
                        } else if (q1dVar.c == 3 && q1dVar.h != null && q1dVar.K != null) {
                            zf4.b("VoiceLive: review: back to the text before the style");
                            q1dVar.n = q1dVar.K;
                            q1dVar.K = null;
                            q1dVar.h.setStyleIcon(null);
                            q1dVar.h.setStyleLabel(null);
                            q1dVar.h.r(q1dVar.n);
                            break;
                        }
                    }
                }
                break;
            case 4:
                u4d u4dVar = (u4d) obj;
                bm.g3(new h6c((Object) u4dVar, i, (Object) u4d.k(u4dVar.R, i), (byte) 6));
                break;
            case 5:
                y5d y5dVar = (y5d) obj;
                if (y5dVar.r && !y5dVar.y && i == y5dVar.l0) {
                    y5dVar.postDelayed(y5dVar.m0, 500L);
                    break;
                }
                break;
            case 6:
                b7d b7dVar = (b7d) obj;
                ArrayList arrayList2 = b7dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) b7dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i6 = 0; i < arrayList2.size() && i6 < split.length; i6++) {
                            ((h9d) arrayList2.get(i)).setText(split[i6]);
                            i++;
                        }
                        b7dVar.d0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                m8d m8dVar = (m8d) obj;
                if (!m8dVar.r && i == m8dVar.K) {
                    m8dVar.M = false;
                    m8dVar.a.g3.O(true);
                    break;
                }
                break;
            case 8:
                tcd tcdVar = (tcd) obj;
                ctc ctcVar = tcdVar.a;
                if (i == -1) {
                    if (ctcVar.c0()) {
                        ctcVar.f0();
                        tcdVar.n();
                    }
                    tcdVar.K = false;
                    break;
                } else if (i == 1) {
                    if (tcdVar.L) {
                        tcdVar.L = false;
                        ctcVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && ctcVar.c0()) {
                    tcdVar.L = true;
                    ctcVar.f0();
                    tcdVar.n();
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

    public /* synthetic */ tpc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
