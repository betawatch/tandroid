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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class aaf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aaf(int i, xjf[] xjfVarArr) {
        this.a = (byte) 3;
        this.b = i;
        this.c = xjfVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        wwf wwfVar;
        CharSequence text;
        byte b = this.a;
        byte b2 = 24;
        Object[] objArr = 0;
        byte b3 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                qaf qafVar = (qaf) obj;
                if (i == qafVar.R1) {
                    if (qafVar.N1) {
                        qafVar.dismiss();
                        break;
                    } else {
                        jaf jafVar = qafVar.v1.f;
                        String str = qafVar.u1;
                        qafVar.t1 = str;
                        jafVar.setText(qaf.H0(str, null, null));
                        break;
                    }
                }
                break;
            case 1:
                abf abfVar = (abf) obj;
                abfVar.V0();
                abfVar.a2 = i;
                qaf.P0(abfVar.Z1);
                abfVar.W0();
                break;
            case 2:
                icf icfVar = (icf) obj;
                za zaVar = icfVar.a;
                if (zaVar != null) {
                    zaVar.k1(new ri(icfVar, i, b2));
                    break;
                }
                break;
            case 3:
                Utilities.v(i + 1, (xjf[]) obj);
                break;
            case 4:
                ((rrf) obj).w.E0(i);
                break;
            case 5:
                ktf ktfVar = (ktf) obj;
                ktfVar.J.setSignalBarCount(i);
                uvf uvfVar = ktfVar.w;
                if (i <= 1) {
                    if (uvfVar.c0 != 3) {
                        uvfVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(uvfVar.L, jq7.d4);
                        uvfVar.S = ofInt;
                        ofInt.addUpdateListener(new svf(uvfVar, (byte) 2));
                        uvfVar.S.setDuration(500L);
                        uvfVar.S.start();
                    }
                    ktfVar.J.c(true);
                    break;
                } else {
                    if (uvfVar.c0 != 2) {
                        uvfVar.c0 = 2;
                        uvfVar.c();
                        ValueAnimator valueAnimator = uvfVar.S;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            uvfVar.S.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(uvfVar.L, 0);
                        uvfVar.S = ofInt2;
                        ofInt2.addUpdateListener(new svf(uvfVar, (byte) 0));
                        uvfVar.S.setDuration(500L);
                        uvfVar.S.start();
                    }
                    ktfVar.J.c(false);
                    break;
                }
            case 6:
                wwf wwfVar2 = (wwf) obj;
                twf twfVar = wwfVar2.a;
                if (wwfVar2.v0) {
                    if (i == 0) {
                        String trim = twfVar.n.trim();
                        if (!trim.isEmpty()) {
                            xc4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = twfVar.b;
                            twfVar.i("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.r3(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = twfVar.n.trim();
                        if (!trim2.isEmpty()) {
                            xc4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = twfVar.b;
                            twfVar.i("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.r3(trim2, new xu1(chatActivityEnterView2, b2));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = twfVar.b;
                                if (twfVar.c == 2) {
                                    cVar3.e();
                                    ku1 ku1Var = cVar3.a.H3;
                                    if (ku1Var != null) {
                                        ku1Var.presentFragment(new ena());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = wwfVar2.l1;
                                float f3 = rectF.left;
                                float f4 = rectF.top;
                                float f5 = wwfVar2.p1;
                                new RectF(f3, f4 + f5, rectF.right, rectF.bottom + f5);
                                if (!twfVar.n.trim().isEmpty() && (wwfVar = twfVar.h) != null) {
                                    c cVar4 = twfVar.b;
                                    lwf lwfVar = new lwf(twfVar, b3);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.H3 != null) {
                                        RectF rectF2 = new RectF();
                                        wwfVar.l(rectF2);
                                        uwf uwfVar = new uwf(wwfVar, wwfVar.getContext(), b3);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + wwfVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + wwfVar.getTop());
                                        uwfVar.setAlpha(0.0f);
                                        chatActivityEnterView3.e2.addView(uwfVar, layoutParams);
                                        uwfVar.post(new ib7((Object) cVar4, (Object) uwfVar, (Object) new t25(wwfVar), (Object) lwfVar, (Object) wwfVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (twfVar.h != null && twfVar.c == 2) {
                            String[] b0 = DictationAsr.b0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(md6.M0(2131744753, null));
                            boolean L = DictationAsr.L();
                            int i2 = L ? 0 : -1;
                            for (int i3 = 0; i3 < b0.length; i3++) {
                                arrayList.add(on3.u(b0[i3]));
                                if (!L && i2 < 0 && DictationAsr.P(b0[i3])) {
                                    i2 = i3 + 1;
                                }
                            }
                            mwf mwfVar = new mwf(twfVar, b0, b3);
                            c cVar5 = twfVar.b;
                            wwf wwfVar3 = twfVar.h;
                            ArrayList A = twf.A(b0, L, mwfVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(wwfVar3.W);
                                if (!rectF3.isEmpty()) {
                                    uwf uwfVar2 = new uwf(wwfVar3, wwfVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + wwfVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + wwfVar3.getTop());
                                    uwfVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.e2.addView(uwfVar2, layoutParams2);
                                    uwfVar2.post(new cv(cVar5, uwfVar2, new pk6(wwfVar3, (byte) 18), arrayList, A, i2, mwfVar));
                                    break;
                                }
                            }
                        }
                    } else if (twfVar.c == 3 && twfVar.h != null && twfVar.N != null) {
                        xc4.b("VoiceLive: review: back to the text before the style");
                        twfVar.n = twfVar.N;
                        twfVar.N = null;
                        twfVar.h.setStyleIcon(null);
                        twfVar.h.setStyleLabel(null);
                        twfVar.h.r(twfVar.n);
                        break;
                    }
                }
                break;
            case 7:
                uzf uzfVar = (uzf) obj;
                pm.h3(new m0f((Object) uzfVar, i, (Object) uzf.k(uzfVar.R, i), (byte) 8));
                break;
            case 8:
                x0g x0gVar = (x0g) obj;
                if (x0gVar.r && !x0gVar.y && i == x0gVar.o0) {
                    x0gVar.postDelayed(x0gVar.p0, 500L);
                    break;
                }
                break;
            case 9:
                y1g y1gVar = (y1g) obj;
                ArrayList arrayList2 = y1gVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) y1gVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i4 = 0; i < arrayList2.size() && i4 < split.length; i4++) {
                            ((a4g) arrayList2.get(i)).setText(split[i4]);
                            i++;
                        }
                        y1gVar.j0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 10:
                j3g j3gVar = (j3g) obj;
                if (!j3gVar.r && i == j3gVar.N) {
                    j3gVar.P = false;
                    j3gVar.a.j3.O(true);
                    break;
                }
                break;
            case 11:
                i7g i7gVar = (i7g) obj;
                aof aofVar = i7gVar.a;
                if (i == -1) {
                    if (aofVar.c0()) {
                        aofVar.f0();
                        i7gVar.n();
                    }
                    i7gVar.N = false;
                    break;
                } else if (i == 1) {
                    if (i7gVar.O) {
                        i7gVar.O = false;
                        aofVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && aofVar.c0()) {
                    i7gVar.O = true;
                    aofVar.f0();
                    i7gVar.n();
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

    public /* synthetic */ aaf(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
