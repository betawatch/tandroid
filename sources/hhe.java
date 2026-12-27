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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hhe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hhe(int i, qhe[] qheVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = qheVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        oue oueVar;
        CharSequence text;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (qhe[]) obj);
                break;
            case 1:
                ((epe) obj).w.E0(i);
                break;
            case 2:
                yqe yqeVar = (yqe) obj;
                yqeVar.J.setSignalBarCount(i);
                mte mteVar = yqeVar.w;
                if (i <= 1) {
                    if (mteVar.c0 != 3) {
                        mteVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(mteVar.L, e38.d4);
                        mteVar.S = ofInt;
                        ofInt.addUpdateListener(new kte(mteVar, (byte) 2));
                        mteVar.S.setDuration(500L);
                        mteVar.S.start();
                    }
                    yqeVar.J.c(true);
                    break;
                } else {
                    if (mteVar.c0 != 2) {
                        mteVar.c0 = 2;
                        mteVar.c();
                        ValueAnimator valueAnimator = mteVar.S;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            mteVar.S.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(mteVar.L, 0);
                        mteVar.S = ofInt2;
                        ofInt2.addUpdateListener(new kte(mteVar, (byte) 0));
                        mteVar.S.setDuration(500L);
                        mteVar.S.start();
                    }
                    yqeVar.J.c(false);
                    break;
                }
            case 3:
                oue oueVar2 = (oue) obj;
                lue lueVar = oueVar2.a;
                if (oueVar2.v0) {
                    if (i == 0) {
                        String trim = lueVar.n.trim();
                        if (!trim.isEmpty()) {
                            mk4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = lueVar.b;
                            lueVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.p3(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = lueVar.n.trim();
                        if (!trim2.isEmpty()) {
                            mk4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = lueVar.b;
                            lueVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.p3(trim2, new fy1(chatActivityEnterView2, (byte) 24));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = lueVar.b;
                                if (lueVar.c == 2) {
                                    cVar3.e();
                                    rx1 rx1Var = cVar3.a.H3;
                                    if (rx1Var != null) {
                                        rx1Var.presentFragment(new z7b());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = oueVar2.l1;
                                float f3 = rectF.left;
                                float f4 = rectF.top;
                                float f5 = oueVar2.p1;
                                new RectF(f3, f4 + f5, rectF.right, rectF.bottom + f5);
                                if (!lueVar.n.trim().isEmpty() && (oueVar = lueVar.h) != null) {
                                    c cVar4 = lueVar.b;
                                    due dueVar = new due(lueVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.H3 != null) {
                                        RectF rectF2 = new RectF();
                                        oueVar.l(rectF2);
                                        mue mueVar = new mue(oueVar, oueVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + oueVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + oueVar.getTop());
                                        mueVar.setAlpha(0.0f);
                                        chatActivityEnterView3.e2.addView(mueVar, layoutParams);
                                        mueVar.post(new yn7((Object) cVar4, (Object) mueVar, (Object) new g4a((Object) oueVar, (byte) 20), (Object) dueVar, (Object) oueVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (lueVar.h != null && lueVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(qo6.M0(2131744789, null));
                            boolean M = DictationAsr.M();
                            int i2 = M ? 0 : -1;
                            for (int i3 = 0; i3 < c0.length; i3++) {
                                arrayList.add(nt3.t(c0[i3]));
                                if (!M && i2 < 0 && DictationAsr.Q(c0[i3])) {
                                    i2 = i3 + 1;
                                }
                            }
                            eue eueVar = new eue(lueVar, c0, b2);
                            c cVar5 = lueVar.b;
                            oue oueVar3 = lueVar.h;
                            ArrayList z = lue.z(c0, M, eueVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(oueVar3.W);
                                if (!rectF3.isEmpty()) {
                                    mue mueVar2 = new mue(oueVar3, oueVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + oueVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + oueVar3.getTop());
                                    mueVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.e2.addView(mueVar2, layoutParams2);
                                    mueVar2.post(new pv(cVar5, mueVar2, new kb5(oueVar3), arrayList, z, i2, eueVar));
                                    break;
                                }
                            }
                        }
                    } else if (lueVar.c == 3 && lueVar.h != null && lueVar.N != null) {
                        mk4.b("VoiceLive: review: back to the text before the style");
                        lueVar.n = lueVar.N;
                        lueVar.N = null;
                        lueVar.h.setStyleIcon(null);
                        lueVar.h.setStyleLabel(null);
                        lueVar.h.r(lueVar.n);
                        break;
                    }
                }
                break;
            case 4:
                rxe rxeVar = (rxe) obj;
                an.h3(new uud((Object) rxeVar, i, (Object) rxe.k(rxeVar.R, i), (byte) 9));
                break;
            case 5:
                vye vyeVar = (vye) obj;
                if (vyeVar.r && !vyeVar.y && i == vyeVar.o0) {
                    vyeVar.postDelayed(vyeVar.p0, 500L);
                    break;
                }
                break;
            case 6:
                yze yzeVar = (yze) obj;
                ArrayList arrayList2 = yzeVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) yzeVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i4 = 0; i < arrayList2.size() && i4 < split.length; i4++) {
                            ((e2f) arrayList2.get(i)).setText(split[i4]);
                            i++;
                        }
                        yzeVar.l0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                k1f k1fVar = (k1f) obj;
                if (!k1fVar.r && i == k1fVar.N) {
                    k1fVar.P = false;
                    k1fVar.a.j3.O(true);
                    break;
                }
                break;
            case 8:
                p5f p5fVar = (p5f) obj;
                rle rleVar = p5fVar.a;
                if (i == -1) {
                    if (rleVar.c0()) {
                        rleVar.f0();
                        p5fVar.n();
                    }
                    p5fVar.N = false;
                    break;
                } else if (i == 1) {
                    if (p5fVar.O) {
                        p5fVar.O = false;
                        rleVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && rleVar.c0()) {
                    p5fVar.O = true;
                    rleVar.f0();
                    p5fVar.n();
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

    public /* synthetic */ hhe(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
