// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lab(cz3 cz3Var, int i) {
        this.a = (byte) 1;
        this.b = cz3Var;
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
                mab mabVar = (mab) obj;
                if (mabVar.isShowing()) {
                    mabVar.z0(true);
                    break;
                }
                break;
            case 1:
                ((cz3) obj).o0(0);
                break;
            case 2:
                wab wabVar = (wab) obj;
                if (!wabVar.x) {
                    wabVar.E = 0.0f;
                    break;
                }
                break;
            case 3:
                rx6.d0(djc.t0).d(2, null, ((qbb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 4:
                ((kdb) obj).b();
                break;
            case 5:
                jt3 jt3Var = (jt3) obj;
                jt3Var.c(jt3Var.b);
                jt3Var.c = false;
                break;
            case 6:
                ((qhb) obj).run();
                break;
            case 7:
                fm9 fm9Var = (fm9) obj;
                fm9Var.c();
                fm9Var.a(true);
                break;
            case 8:
                ((qdb) obj).a(null);
                break;
            case 9:
                ((yeb) obj).K();
                break;
            case 10:
                ffb ffbVar = (ffb) obj;
                ArrayList arrayList3 = ffbVar.c;
                if (arrayList3 != null) {
                    ffbVar.a.Z0 = arrayList3;
                }
                zd8 zd8Var = ffbVar.a;
                long j = ffbVar.b;
                if (zd8Var.b1 != j || zd8Var.Z0 != null) {
                    zd8Var.b1 = j;
                    zd8Var.b1();
                    zd8Var.Z0();
                    zd8Var.W0(true);
                    TL_stories.PeerStories peerStories = zd8Var.j0.Q0;
                    meb mebVar = zd8Var.s1;
                    if (peerStories == null) {
                        TL_stories.PeerStories x = mebVar.x(j);
                        if (x == null) {
                            x = mebVar.y(j);
                            z = true;
                        }
                        mebVar.U(x, z);
                        break;
                    } else {
                        mebVar.U(peerStories, true);
                        break;
                    }
                }
                break;
            case 11:
                ((ec6) obj).e(true);
                break;
            case 12:
                ((cgb) obj).requestLayout();
                break;
            case 13:
                chb chbVar = (chb) obj;
                xl5 xl5Var = chbVar.c;
                if (xl5Var != null) {
                    xl5Var.f(true);
                    chbVar.c = null;
                }
                chbVar.b(false);
                break;
            case 14:
                ahb ahbVar = (ahb) obj;
                if (ahbVar.w) {
                    ahbVar.F = true;
                    ahbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    ahbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    ahbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    ahbVar.invalidate();
                    break;
                }
                break;
            case 15:
                l61 l61Var = (l61) obj;
                if (l61Var != null) {
                    l61Var.setLoading(false);
                    break;
                }
                break;
            case 16:
                ((bib) ((raa) obj).n).fullScroll(ru7.N1);
                break;
            case 17:
                akb akbVar = (akb) obj;
                akbVar.U.onTouchEvent(am.S());
                akbVar.T.U(am.S());
                break;
            case 18:
                bkb bkbVar = (bkb) ((rx4) obj).o0;
                bkbVar.u(true);
                bkbVar.B0.setCameraThumb(bkbVar.z());
                break;
            case 19:
                gjb gjbVar = (gjb) obj;
                bkb bkbVar2 = gjbVar.c0;
                if (!bkbVar2.R1 && !bkbVar2.Q1 && bkbVar2.C0 != null && bkbVar2.g0 == 0 && bkbVar2.n1 != null) {
                    String M0 = jh6.M0(gjbVar.isFrontface() ? 2131744286 : 2131744285, null);
                    xl5 xl5Var2 = bkbVar2.n1;
                    xl5Var2.h = xl5.a(M0, xl5Var2.getTextPaint());
                    bkbVar2.n1.u(M0);
                    bkbVar2.n1.w();
                    li7.e1().edit().putInt("storysvddualhint", li7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    break;
                }
                break;
            case 20:
                ((lf0) obj).setVisibility(8);
                break;
            case 21:
                ukb ukbVar = ((dkb) obj).b;
                try {
                    ikb ikbVar = ukbVar.s;
                    if (ikbVar != null) {
                        if (ukbVar.b) {
                            am.E2(ikbVar);
                        } else {
                            ukbVar.n.removeView(ikbVar);
                        }
                        ukbVar.s = null;
                        ukbVar.q();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 22:
                ((ikb) obj).i0.O(true);
                break;
            case 23:
                jnb jnbVar = (jnb) obj;
                int i = jnbVar.a;
                jnbVar.I = null;
                hnb hnbVar = jnbVar.c;
                if (hnbVar != null && hnbVar.getEditField() != null && jnbVar.c.getFieldText() != null) {
                    if (!jnbVar.c.a()) {
                        int selectionStart = jnbVar.c.getEditField().getSelectionStart();
                        int selectionEnd = jnbVar.c.getEditField().getSelectionEnd();
                        if (selectionStart == selectionEnd) {
                            CharSequence fieldText = jnbVar.c.getFieldText();
                            boolean z2 = fieldText instanceof Spanned;
                            xx3[] xx3VarArr = z2 ? (xx3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, xx3.class) : null;
                            if (xx3VarArr != null && xx3VarArr.length > 0 && uma.E && djc.h(i).p()) {
                                xx3 xx3Var = xx3VarArr[xx3VarArr.length - 1];
                                if (xx3Var != null) {
                                    Spanned spanned = (Spanned) fieldText;
                                    int spanStart = spanned.getSpanStart(xx3Var);
                                    int spanEnd = spanned.getSpanEnd(xx3Var);
                                    if (selectionStart == spanEnd) {
                                        String substring = fieldText.toString().substring(spanStart, spanEnd);
                                        jnbVar.s = true;
                                        jnbVar.b();
                                        jnbVar.W = xx3Var;
                                        jnbVar.c0 = null;
                                        jnbVar.b0 = null;
                                        String str = jnbVar.K;
                                        if (str == null || jnbVar.J != 2 || !str.equals(substring) || jnbVar.y || (arrayList2 = jnbVar.x) == null || arrayList2.isEmpty()) {
                                            int i2 = jnbVar.L + 1;
                                            jnbVar.L = i2;
                                            Runnable runnable = jnbVar.N;
                                            if (runnable != null) {
                                                am.r(runnable);
                                            }
                                            jnbVar.N = new hz8((Object) jnbVar, (Object) substring, i2, (byte) 25);
                                            ArrayList arrayList4 = jnbVar.x;
                                            if (arrayList4 == null || arrayList4.isEmpty()) {
                                                am.g3(jnbVar.N, 600L);
                                            } else {
                                                jnbVar.N.run();
                                            }
                                        } else {
                                            jnbVar.w = false;
                                            jnbVar.b();
                                            pgb pgbVar = jnbVar.d;
                                            if (pgbVar != null) {
                                                pgbVar.setVisibility(0);
                                                jnbVar.d.invalidate();
                                            }
                                        }
                                        pgb pgbVar2 = jnbVar.d;
                                        if (pgbVar2 != null) {
                                            pgbVar2.invalidate();
                                            break;
                                        }
                                    }
                                }
                            } else {
                                an[] anVarArr = z2 ? (an[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, an.class) : null;
                                if ((anVarArr == null || anVarArr.length == 0) && selectionEnd < 52) {
                                    jnbVar.s = true;
                                    jnbVar.b();
                                    jnbVar.W = null;
                                    String substring2 = fieldText.toString().substring(0, selectionEnd);
                                    String str2 = jnbVar.K;
                                    if (str2 == null || jnbVar.J != 1 || !str2.equals(substring2) || jnbVar.y || (arrayList = jnbVar.x) == null || arrayList.isEmpty()) {
                                        int i3 = jnbVar.L + 1;
                                        jnbVar.L = i3;
                                        long currentTimeMillis = System.currentTimeMillis();
                                        if (jnbVar.M == null || Math.abs(currentTimeMillis - jnbVar.O) > 360) {
                                            jnbVar.O = currentTimeMillis;
                                            G0 = am.G0();
                                        } else {
                                            jnbVar.O = currentTimeMillis;
                                            G0 = jnbVar.M;
                                        }
                                        String[] strArr = G0;
                                        String[] strArr2 = jnbVar.M;
                                        if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                            rx6.d0(i).O(strArr, false);
                                        }
                                        jnbVar.M = strArr;
                                        Runnable runnable2 = jnbVar.N;
                                        if (runnable2 != null) {
                                            am.r(runnable2);
                                            jnbVar.N = null;
                                        }
                                        jnbVar.N = new cka((Object) jnbVar, (Object) strArr, (Object) substring2, i3, (byte) 10);
                                        ArrayList arrayList5 = jnbVar.x;
                                        if (arrayList5 == null || arrayList5.isEmpty()) {
                                            am.g3(jnbVar.N, 600L);
                                        } else {
                                            jnbVar.N.run();
                                        }
                                    } else {
                                        jnbVar.w = false;
                                        jnbVar.b();
                                        jnbVar.d.setVisibility(0);
                                        jnbVar.a0 = am.M(10.0f);
                                        jnbVar.d.invalidate();
                                    }
                                    pgb pgbVar3 = jnbVar.d;
                                    if (pgbVar3 != null) {
                                        pgbVar3.invalidate();
                                        break;
                                    }
                                }
                            }
                            Runnable runnable3 = jnbVar.N;
                            if (runnable3 != null) {
                                am.r(runnable3);
                                jnbVar.N = null;
                            }
                            jnbVar.s = false;
                            pgb pgbVar4 = jnbVar.d;
                            if (pgbVar4 != null) {
                                pgbVar4.invalidate();
                                break;
                            }
                        } else {
                            jnbVar.s = false;
                            pgb pgbVar5 = jnbVar.d;
                            if (pgbVar5 != null) {
                                pgbVar5.invalidate();
                                break;
                            }
                        }
                    } else {
                        jnbVar.s = false;
                        pgb pgbVar6 = jnbVar.d;
                        if (pgbVar6 != null) {
                            pgbVar6.invalidate();
                            break;
                        }
                    }
                } else {
                    jnbVar.s = false;
                    jnbVar.w = true;
                    pgb pgbVar7 = jnbVar.d;
                    if (pgbVar7 != null) {
                        pgbVar7.invalidate();
                        break;
                    }
                }
                break;
            case 24:
                uob uobVar = (uob) obj;
                uobVar.L = null;
                uobVar.b();
                break;
            case 25:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                break;
            case 26:
                cqb cqbVar = (cqb) obj;
                vsa vsaVar = cqbVar.V;
                if (vsaVar != null && cqbVar.b0 != -1) {
                    vsaVar.a();
                    break;
                }
                break;
            case 27:
                msb msbVar = (msb) obj;
                x27 x27Var = msbVar.b;
                int i4 = djc.t0;
                msbVar.c = i4;
                msbVar.d = am.d1(li7.s1(i4).Z3, "auto_lastSelectedDialog", 0L);
                msbVar.e = false;
                msbVar.f = false;
                msbVar.g.clear();
                msbVar.h.b();
                msbVar.i.b();
                msbVar.j.b();
                msbVar.k.b();
                msbVar.l.b();
                try {
                    x27Var.s0(null);
                    ((k27) x27Var.b).a.setQueueTitle(null);
                    break;
                } catch (Throwable unused2) {
                    return;
                }
            case 28:
                ru7.f(((lsb) obj).g.c).k(ru7.i2, 0);
                break;
            default:
                am.H3(((bub) obj).s0);
                break;
        }
    }

    public /* synthetic */ lab(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
