// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ucb) obj).b();
                break;
            case 1:
                ht3 ht3Var = (ht3) obj;
                ht3Var.c(ht3Var.b);
                ht3Var.c = false;
                break;
            case 2:
                ((ahb) obj).run();
                break;
            case 3:
                tl9 tl9Var = (tl9) obj;
                tl9Var.c();
                tl9Var.a(true);
                break;
            case 4:
                ((adb) obj).a(null);
                break;
            case 5:
                ((ieb) obj).K();
                break;
            case 6:
                peb pebVar = (peb) obj;
                ArrayList arrayList3 = pebVar.c;
                if (arrayList3 != null) {
                    pebVar.a.Z0 = arrayList3;
                }
                dd8 dd8Var = pebVar.a;
                long j = pebVar.b;
                if (dd8Var.b1 != j || dd8Var.Z0 != null) {
                    dd8Var.b1 = j;
                    dd8Var.b1();
                    dd8Var.Z0();
                    dd8Var.W0(true);
                    TL_stories.PeerStories peerStories = dd8Var.j0.Q0;
                    vdb vdbVar = dd8Var.s1;
                    if (peerStories == null) {
                        TL_stories.PeerStories x = vdbVar.x(j);
                        if (x == null) {
                            x = vdbVar.y(j);
                            z = true;
                        }
                        vdbVar.U(x, z);
                        break;
                    } else {
                        vdbVar.U(peerStories, true);
                        break;
                    }
                }
                break;
            case 7:
                ((ab6) obj).e(true);
                break;
            case 8:
                ((mfb) obj).requestLayout();
                break;
            case 9:
                mgb mgbVar = (mgb) obj;
                uk5 uk5Var = mgbVar.c;
                if (uk5Var != null) {
                    uk5Var.f(true);
                    mgbVar.c = null;
                }
                mgbVar.b(false);
                break;
            case 10:
                kgb kgbVar = (kgb) obj;
                if (kgbVar.w) {
                    kgbVar.F = true;
                    kgbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    kgbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    kgbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    kgbVar.invalidate();
                    break;
                }
                break;
            case 11:
                g61 g61Var = (g61) obj;
                if (g61Var != null) {
                    g61Var.setLoading(false);
                    break;
                }
                break;
            case 12:
                ((lhb) ((daa) obj).n).fullScroll(yt7.N1);
                break;
            case 13:
                jjb jjbVar = (jjb) obj;
                jjbVar.U.onTouchEvent(ul.S());
                jjbVar.T.G(ul.S());
                break;
            case 14:
                kjb kjbVar = (kjb) ((px4) obj).o0;
                kjbVar.u(true);
                kjbVar.B0.setCameraThumb(kjbVar.z());
                break;
            case 15:
                pib pibVar = (pib) obj;
                kjb kjbVar2 = pibVar.c0;
                if (!kjbVar2.R1 && !kjbVar2.Q1 && kjbVar2.C0 != null && kjbVar2.g0 == 0 && kjbVar2.n1 != null) {
                    String M0 = fg6.M0(pibVar.isFrontface() ? 2131744309 : 2131744308, null);
                    uk5 uk5Var2 = kjbVar2.n1;
                    uk5Var2.h = uk5.a(M0, uk5Var2.getTextPaint());
                    kjbVar2.n1.u(M0);
                    kjbVar2.n1.w();
                    qh7.e1().edit().putInt("storysvddualhint", qh7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    break;
                }
                break;
            case 16:
                ((gf0) obj).setVisibility(8);
                break;
            case 17:
                dkb dkbVar = ((mjb) obj).b;
                try {
                    rjb rjbVar = dkbVar.s;
                    if (rjbVar != null) {
                        if (dkbVar.b) {
                            ul.D2(rjbVar);
                        } else {
                            dkbVar.n.removeView(rjbVar);
                        }
                        dkbVar.s = null;
                        dkbVar.q();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 18:
                ((rjb) obj).i0.O(true);
                break;
            case 19:
                rmb rmbVar = (rmb) obj;
                int i = rmbVar.a;
                rmbVar.I = null;
                pmb pmbVar = rmbVar.c;
                if (pmbVar != null && pmbVar.getEditField() != null && rmbVar.c.getFieldText() != null) {
                    if (!rmbVar.c.a()) {
                        int selectionStart = rmbVar.c.getEditField().getSelectionStart();
                        int selectionEnd = rmbVar.c.getEditField().getSelectionEnd();
                        if (selectionStart == selectionEnd) {
                            CharSequence fieldText = rmbVar.c.getFieldText();
                            boolean z2 = fieldText instanceof Spanned;
                            vx3[] vx3VarArr = z2 ? (vx3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, vx3.class) : null;
                            if (vx3VarArr != null && vx3VarArr.length > 0 && fma.E && uic.h(i).p()) {
                                vx3 vx3Var = vx3VarArr[vx3VarArr.length - 1];
                                if (vx3Var != null) {
                                    Spanned spanned = (Spanned) fieldText;
                                    int spanStart = spanned.getSpanStart(vx3Var);
                                    int spanEnd = spanned.getSpanEnd(vx3Var);
                                    if (selectionStart == spanEnd) {
                                        String substring = fieldText.toString().substring(spanStart, spanEnd);
                                        rmbVar.s = true;
                                        rmbVar.b();
                                        rmbVar.W = vx3Var;
                                        rmbVar.c0 = null;
                                        rmbVar.b0 = null;
                                        String str = rmbVar.K;
                                        if (str == null || rmbVar.J != 2 || !str.equals(substring) || rmbVar.y || (arrayList2 = rmbVar.x) == null || arrayList2.isEmpty()) {
                                            int i2 = rmbVar.L + 1;
                                            rmbVar.L = i2;
                                            Runnable runnable = rmbVar.N;
                                            if (runnable != null) {
                                                ul.r(runnable);
                                            }
                                            rmbVar.N = new j69((Object) rmbVar, (Object) substring, i2, (byte) 23);
                                            ArrayList arrayList4 = rmbVar.x;
                                            if (arrayList4 == null || arrayList4.isEmpty()) {
                                                ul.f3(rmbVar.N, 600L);
                                            } else {
                                                rmbVar.N.run();
                                            }
                                        } else {
                                            rmbVar.w = false;
                                            rmbVar.b();
                                            zfb zfbVar = rmbVar.d;
                                            if (zfbVar != null) {
                                                zfbVar.setVisibility(0);
                                                rmbVar.d.invalidate();
                                            }
                                        }
                                        zfb zfbVar2 = rmbVar.d;
                                        if (zfbVar2 != null) {
                                            zfbVar2.invalidate();
                                            break;
                                        }
                                    }
                                }
                            } else {
                                um[] umVarArr = z2 ? (um[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, um.class) : null;
                                if ((umVarArr == null || umVarArr.length == 0) && selectionEnd < 52) {
                                    rmbVar.s = true;
                                    rmbVar.b();
                                    rmbVar.W = null;
                                    String substring2 = fieldText.toString().substring(0, selectionEnd);
                                    String str2 = rmbVar.K;
                                    if (str2 == null || rmbVar.J != 1 || !str2.equals(substring2) || rmbVar.y || (arrayList = rmbVar.x) == null || arrayList.isEmpty()) {
                                        int i3 = rmbVar.L + 1;
                                        rmbVar.L = i3;
                                        long currentTimeMillis = System.currentTimeMillis();
                                        if (rmbVar.M == null || Math.abs(currentTimeMillis - rmbVar.O) > 360) {
                                            rmbVar.O = currentTimeMillis;
                                            G0 = ul.G0();
                                        } else {
                                            rmbVar.O = currentTimeMillis;
                                            G0 = rmbVar.M;
                                        }
                                        String[] strArr = G0;
                                        String[] strArr2 = rmbVar.M;
                                        if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                            yw6.d0(i).O(strArr, false);
                                        }
                                        rmbVar.M = strArr;
                                        Runnable runnable2 = rmbVar.N;
                                        if (runnable2 != null) {
                                            ul.r(runnable2);
                                            rmbVar.N = null;
                                        }
                                        rmbVar.N = new xla((Object) rmbVar, (Object) strArr, (Object) substring2, i3, (byte) 8);
                                        ArrayList arrayList5 = rmbVar.x;
                                        if (arrayList5 == null || arrayList5.isEmpty()) {
                                            ul.f3(rmbVar.N, 600L);
                                        } else {
                                            rmbVar.N.run();
                                        }
                                    } else {
                                        rmbVar.w = false;
                                        rmbVar.b();
                                        rmbVar.d.setVisibility(0);
                                        rmbVar.a0 = ul.M(10.0f);
                                        rmbVar.d.invalidate();
                                    }
                                    zfb zfbVar3 = rmbVar.d;
                                    if (zfbVar3 != null) {
                                        zfbVar3.invalidate();
                                        break;
                                    }
                                }
                            }
                            Runnable runnable3 = rmbVar.N;
                            if (runnable3 != null) {
                                ul.r(runnable3);
                                rmbVar.N = null;
                            }
                            rmbVar.s = false;
                            zfb zfbVar4 = rmbVar.d;
                            if (zfbVar4 != null) {
                                zfbVar4.invalidate();
                                break;
                            }
                        } else {
                            rmbVar.s = false;
                            zfb zfbVar5 = rmbVar.d;
                            if (zfbVar5 != null) {
                                zfbVar5.invalidate();
                                break;
                            }
                        }
                    } else {
                        rmbVar.s = false;
                        zfb zfbVar6 = rmbVar.d;
                        if (zfbVar6 != null) {
                            zfbVar6.invalidate();
                            break;
                        }
                    }
                } else {
                    rmbVar.s = false;
                    rmbVar.w = true;
                    zfb zfbVar7 = rmbVar.d;
                    if (zfbVar7 != null) {
                        zfbVar7.invalidate();
                        break;
                    }
                }
                break;
            case 20:
                cob cobVar = (cob) obj;
                cobVar.L = null;
                cobVar.b();
                break;
            case 21:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                break;
            case 22:
                kpb kpbVar = (kpb) obj;
                gsa gsaVar = kpbVar.V;
                if (gsaVar != null && kpbVar.b0 != -1) {
                    gsaVar.a();
                    break;
                }
                break;
            case 23:
                vrb vrbVar = (vrb) obj;
                f27 f27Var = vrbVar.b;
                int i4 = uic.t0;
                vrbVar.c = i4;
                vrbVar.d = ul.c1(qh7.s1(i4).Z3, "auto_lastSelectedDialog", 0L);
                vrbVar.e = false;
                vrbVar.f = false;
                vrbVar.g.clear();
                vrbVar.h.b();
                vrbVar.i.b();
                vrbVar.j.b();
                vrbVar.k.b();
                vrbVar.l.b();
                try {
                    f27Var.t0(null);
                    ((s17) f27Var.b).a.setQueueTitle(null);
                    break;
                } catch (Throwable unused2) {
                    return;
                }
            case 24:
                yt7.f(((urb) obj).g.c).k(yt7.i2, 0);
                break;
            case 25:
                ul.G3(((ktb) obj).s0);
                break;
            case 26:
                fub fubVar = (fub) obj;
                fubVar.C.invalidate();
                fubVar.R();
                break;
            case 27:
                ((fub) ((cw3) obj).c).R();
                break;
            case 28:
                ((hub) obj).a();
                break;
            default:
                sub subVar = (sub) obj;
                subVar.P = true;
                subVar.M.onFirstFrameRendered();
                break;
        }
    }
}
