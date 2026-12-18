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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pvc(int i, yvc[] yvcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = yvcVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        v8d v8dVar;
        CharSequence text;
        byte b = this.a;
        Object[] objArr = 0;
        byte b2 = 1;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i + 1, (yvc[]) obj);
                break;
            case 1:
                ((o3d) obj).w.E0(i);
                break;
            case 2:
                i5d i5dVar = (i5d) obj;
                i5dVar.J.setSignalBarCount(i);
                u7d u7dVar = i5dVar.w;
                if (i <= 1) {
                    if (u7dVar.c0 != 3) {
                        u7dVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(u7dVar.L, v18.d4);
                        u7dVar.S = ofInt;
                        ofInt.addUpdateListener(new s7d(u7dVar, (byte) 2));
                        u7dVar.S.setDuration(500L);
                        u7dVar.S.start();
                    }
                    i5dVar.J.c(true);
                    break;
                } else {
                    if (u7dVar.c0 != 2) {
                        u7dVar.c0 = 2;
                        u7dVar.c();
                        ValueAnimator valueAnimator = u7dVar.S;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllUpdateListeners();
                            u7dVar.S.cancel();
                        }
                        ValueAnimator ofInt2 = ValueAnimator.ofInt(u7dVar.L, 0);
                        u7dVar.S = ofInt2;
                        ofInt2.addUpdateListener(new s7d(u7dVar, (byte) 0));
                        u7dVar.S.setDuration(500L);
                        u7dVar.S.start();
                    }
                    i5dVar.J.c(false);
                    break;
                }
            case 3:
                v8d v8dVar2 = (v8d) obj;
                s8d s8dVar = v8dVar2.a;
                if (v8dVar2.v0) {
                    if (i == 0) {
                        String trim = s8dVar.n.trim();
                        if (!trim.isEmpty()) {
                            pj4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = s8dVar.b;
                            s8dVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.j9;
                            chatActivityEnterView.j3(trim, null);
                            break;
                        }
                    } else if (i == 1) {
                        String trim2 = s8dVar.n.trim();
                        if (!trim2.isEmpty()) {
                            pj4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = s8dVar.b;
                            s8dVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.j9;
                            chatActivityEnterView2.j3(trim2, new ox1(chatActivityEnterView2, (byte) 22));
                            break;
                        }
                    } else if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                c cVar3 = s8dVar.b;
                                if (s8dVar.c == 2) {
                                    cVar3.e();
                                    zw1 zw1Var = cVar3.a.H3;
                                    if (zw1Var != null) {
                                        zw1Var.presentFragment(new k6b());
                                        break;
                                    }
                                }
                            } else {
                                RectF rectF = v8dVar2.l1;
                                float f3 = rectF.left;
                                float f4 = rectF.top;
                                float f5 = v8dVar2.p1;
                                new RectF(f3, f4 + f5, rectF.right, rectF.bottom + f5);
                                if (!s8dVar.n.trim().isEmpty() && (v8dVar = s8dVar.h) != null) {
                                    c cVar4 = s8dVar.b;
                                    l8d l8dVar = new l8d(s8dVar, b2);
                                    ChatActivityEnterView chatActivityEnterView3 = cVar4.a;
                                    if (chatActivityEnterView3.H3 != null) {
                                        RectF rectF2 = new RectF();
                                        v8dVar.l(rectF2);
                                        t8d t8dVar = new t8d(v8dVar, v8dVar.getContext(), b2);
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF2.width(), (int) rectF2.height());
                                        layoutParams.gravity = 51;
                                        layoutParams.leftMargin = (int) (rectF2.left + v8dVar.getLeft());
                                        layoutParams.topMargin = (int) (rectF2.top + v8dVar.getTop());
                                        t8dVar.setAlpha(0.0f);
                                        chatActivityEnterView3.e2.addView(t8dVar, layoutParams);
                                        t8dVar.post(new nm7((Object) cVar4, (Object) t8dVar, (Object) new y2a((Object) v8dVar, (byte) 20), (Object) l8dVar, (Object) v8dVar, (byte) 21));
                                        break;
                                    }
                                }
                            }
                        } else if (s8dVar.h != null && s8dVar.c == 2) {
                            String[] S = DictationAsr.S();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(on6.M0(2131744860, null));
                            boolean C = DictationAsr.C();
                            int i2 = C ? 0 : -1;
                            for (int i3 = 0; i3 < S.length; i3++) {
                                arrayList.add(ns3.t(S[i3]));
                                if (!C && i2 < 0 && DictationAsr.G(S[i3])) {
                                    i2 = i3 + 1;
                                }
                            }
                            m8d m8dVar = new m8d(s8dVar, S, b2);
                            c cVar5 = s8dVar.b;
                            v8d v8dVar3 = s8dVar.h;
                            ArrayList z = s8d.z(S, C, m8dVar);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                rectF3.set(v8dVar3.W);
                                if (!rectF3.isEmpty()) {
                                    t8d t8dVar2 = new t8d(v8dVar3, v8dVar3.getContext(), objArr == true ? 1 : 0);
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                    layoutParams2.gravity = 51;
                                    layoutParams2.leftMargin = (int) (rectF3.left + v8dVar3.getLeft());
                                    layoutParams2.topMargin = (int) (rectF3.top + v8dVar3.getTop());
                                    t8dVar2.setAlpha(0.0f);
                                    chatActivityEnterView4.e2.addView(t8dVar2, layoutParams2);
                                    t8dVar2.post(new ru(cVar5, t8dVar2, new ha5(v8dVar3), arrayList, z, i2, m8dVar));
                                    break;
                                }
                            }
                        }
                    } else if (s8dVar.c == 3 && s8dVar.h != null && s8dVar.N != null) {
                        pj4.b("VoiceLive: review: back to the text before the style");
                        s8dVar.n = s8dVar.N;
                        s8dVar.N = null;
                        s8dVar.h.setStyleIcon(null);
                        s8dVar.h.setStyleLabel(null);
                        s8dVar.h.r(s8dVar.n);
                        break;
                    }
                }
                break;
            case 4:
                xbd xbdVar = (xbd) obj;
                cm.f3(new xac((Object) xbdVar, i, (Object) xbd.k(xbdVar.R, i), (byte) 7));
                break;
            case 5:
                add addVar = (add) obj;
                if (addVar.r && !addVar.y && i == addVar.o0) {
                    addVar.postDelayed(addVar.p0, 500L);
                    break;
                }
                break;
            case 6:
                ced cedVar = (ced) obj;
                ArrayList arrayList2 = cedVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) cedVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i4 = 0; i < arrayList2.size() && i4 < split.length; i4++) {
                            ((igd) arrayList2.get(i)).setText(split[i4]);
                            i++;
                        }
                        cedVar.k0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 7:
                nfd nfdVar = (nfd) obj;
                if (!nfdVar.r && i == nfdVar.N) {
                    nfdVar.P = false;
                    nfdVar.a.k3.O(true);
                    break;
                }
                break;
            case 8:
                vjd vjdVar = (vjd) obj;
                b0d b0dVar = vjdVar.a;
                if (i == -1) {
                    if (b0dVar.c0()) {
                        b0dVar.f0();
                        vjdVar.n();
                    }
                    vjdVar.N = false;
                    break;
                } else if (i == 1) {
                    if (vjdVar.O) {
                        vjdVar.O = false;
                        b0dVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && b0dVar.c0()) {
                    vjdVar.O = true;
                    b0dVar.f0();
                    vjdVar.n();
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

    public /* synthetic */ pvc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
