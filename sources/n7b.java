// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n7b(ez3 ez3Var, int i) {
        this.a = (byte) 3;
        this.b = ez3Var;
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
                v11.u(((o7b) obj).getContext(), kh6.M0(2131744556, null));
                break;
            case 1:
                hab habVar = (hab) obj;
                habVar.n0.a(habVar.k0.f0, habVar.l0.isAttachedToWindow());
                break;
            case 2:
                qab qabVar = (qab) obj;
                if (qabVar.isShowing()) {
                    qabVar.z0(true);
                    break;
                }
                break;
            case 3:
                ((ez3) obj).o0(0);
                break;
            case 4:
                abb abbVar = (abb) obj;
                if (!abbVar.x) {
                    abbVar.E = 0.0f;
                    break;
                }
                break;
            case 5:
                dy6.d0(njc.t0).d(2, null, ((ubb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 6:
                ((pdb) obj).b();
                break;
            case 7:
                lt3 lt3Var = (lt3) obj;
                lt3Var.c(lt3Var.b);
                lt3Var.c = false;
                break;
            case 8:
                ((vhb) obj).run();
                break;
            case 9:
                nm9 nm9Var = (nm9) obj;
                nm9Var.c();
                nm9Var.a(true);
                break;
            case 10:
                ((vdb) obj).a(null);
                break;
            case 11:
                ((dfb) obj).K();
                break;
            case 12:
                kfb kfbVar = (kfb) obj;
                ArrayList arrayList3 = kfbVar.c;
                if (arrayList3 != null) {
                    kfbVar.a.Z0 = arrayList3;
                }
                ie8 ie8Var = kfbVar.a;
                long j = kfbVar.b;
                if (ie8Var.b1 != j || ie8Var.Z0 != null) {
                    ie8Var.b1 = j;
                    ie8Var.b1();
                    ie8Var.Z0();
                    ie8Var.W0(true);
                    TL_stories.PeerStories peerStories = ie8Var.j0.Q0;
                    reb rebVar = ie8Var.s1;
                    if (peerStories == null) {
                        TL_stories.PeerStories x = rebVar.x(j);
                        if (x == null) {
                            x = rebVar.y(j);
                            z = true;
                        }
                        rebVar.U(x, z);
                        break;
                    } else {
                        rebVar.U(peerStories, true);
                        break;
                    }
                }
                break;
            case 13:
                ((fc6) obj).e(true);
                break;
            case 14:
                ((hgb) obj).requestLayout();
                break;
            case 15:
                hhb hhbVar = (hhb) obj;
                yl5 yl5Var = hhbVar.c;
                if (yl5Var != null) {
                    yl5Var.f(true);
                    hhbVar.c = null;
                }
                hhbVar.b(false);
                break;
            case 16:
                fhb fhbVar = (fhb) obj;
                if (fhbVar.w) {
                    fhbVar.F = true;
                    fhbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    fhbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    fhbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    fhbVar.invalidate();
                    break;
                }
                break;
            case 17:
                l61 l61Var = (l61) obj;
                if (l61Var != null) {
                    l61Var.setLoading(false);
                    break;
                }
                break;
            case 18:
                ((hib) ((yaa) obj).n).fullScroll(dv7.N1);
                break;
            case 19:
                fkb fkbVar = (fkb) obj;
                fkbVar.U.onTouchEvent(bm.S());
                fkbVar.T.I(bm.S());
                break;
            case 20:
                gkb gkbVar = (gkb) ((tx4) obj).o0;
                gkbVar.u(true);
                gkbVar.B0.setCameraThumb(gkbVar.z());
                break;
            case 21:
                ljb ljbVar = (ljb) obj;
                gkb gkbVar2 = ljbVar.c0;
                if (!gkbVar2.R1 && !gkbVar2.Q1 && gkbVar2.C0 != null && gkbVar2.g0 == 0 && gkbVar2.n1 != null) {
                    String M0 = kh6.M0(ljbVar.isFrontface() ? 2131744300 : 2131744299, null);
                    yl5 yl5Var2 = gkbVar2.n1;
                    yl5Var2.h = yl5.a(M0, yl5Var2.getTextPaint());
                    gkbVar2.n1.u(M0);
                    gkbVar2.n1.w();
                    xi7.e1().edit().putInt("storysvddualhint", xi7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    break;
                }
                break;
            case 22:
                ((lf0) obj).setVisibility(8);
                break;
            case 23:
                zkb zkbVar = ((ikb) obj).b;
                try {
                    nkb nkbVar = zkbVar.s;
                    if (nkbVar != null) {
                        if (zkbVar.b) {
                            bm.E2(nkbVar);
                        } else {
                            zkbVar.n.removeView(nkbVar);
                        }
                        zkbVar.s = null;
                        zkbVar.q();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 24:
                ((nkb) obj).i0.O(true);
                break;
            case 25:
                nnb nnbVar = (nnb) obj;
                int i = nnbVar.a;
                nnbVar.I = null;
                lnb lnbVar = nnbVar.c;
                if (lnbVar != null && lnbVar.getEditField() != null && nnbVar.c.getFieldText() != null) {
                    if (!nnbVar.c.a()) {
                        int selectionStart = nnbVar.c.getEditField().getSelectionStart();
                        int selectionEnd = nnbVar.c.getEditField().getSelectionEnd();
                        if (selectionStart == selectionEnd) {
                            CharSequence fieldText = nnbVar.c.getFieldText();
                            boolean z2 = fieldText instanceof Spanned;
                            ay3[] ay3VarArr = z2 ? (ay3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, ay3.class) : null;
                            if (ay3VarArr != null && ay3VarArr.length > 0 && bna.E && njc.h(i).p()) {
                                ay3 ay3Var = ay3VarArr[ay3VarArr.length - 1];
                                if (ay3Var != null) {
                                    Spanned spanned = (Spanned) fieldText;
                                    int spanStart = spanned.getSpanStart(ay3Var);
                                    int spanEnd = spanned.getSpanEnd(ay3Var);
                                    if (selectionStart == spanEnd) {
                                        String substring = fieldText.toString().substring(spanStart, spanEnd);
                                        nnbVar.s = true;
                                        nnbVar.b();
                                        nnbVar.W = ay3Var;
                                        nnbVar.c0 = null;
                                        nnbVar.b0 = null;
                                        String str = nnbVar.K;
                                        if (str == null || nnbVar.J != 2 || !str.equals(substring) || nnbVar.y || (arrayList2 = nnbVar.x) == null || arrayList2.isEmpty()) {
                                            int i2 = nnbVar.L + 1;
                                            nnbVar.L = i2;
                                            Runnable runnable = nnbVar.N;
                                            if (runnable != null) {
                                                bm.r(runnable);
                                            }
                                            nnbVar.N = new qz8((Object) nnbVar, (Object) substring, i2, (byte) 25);
                                            ArrayList arrayList4 = nnbVar.x;
                                            if (arrayList4 == null || arrayList4.isEmpty()) {
                                                bm.g3(nnbVar.N, 600L);
                                            } else {
                                                nnbVar.N.run();
                                            }
                                        } else {
                                            nnbVar.w = false;
                                            nnbVar.b();
                                            rcb rcbVar = nnbVar.d;
                                            if (rcbVar != null) {
                                                rcbVar.setVisibility(0);
                                                nnbVar.d.invalidate();
                                            }
                                        }
                                        rcb rcbVar2 = nnbVar.d;
                                        if (rcbVar2 != null) {
                                            rcbVar2.invalidate();
                                            break;
                                        }
                                    }
                                }
                            } else {
                                bn[] bnVarArr = z2 ? (bn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, bn.class) : null;
                                if ((bnVarArr == null || bnVarArr.length == 0) && selectionEnd < 52) {
                                    nnbVar.s = true;
                                    nnbVar.b();
                                    nnbVar.W = null;
                                    String substring2 = fieldText.toString().substring(0, selectionEnd);
                                    String str2 = nnbVar.K;
                                    if (str2 == null || nnbVar.J != 1 || !str2.equals(substring2) || nnbVar.y || (arrayList = nnbVar.x) == null || arrayList.isEmpty()) {
                                        int i3 = nnbVar.L + 1;
                                        nnbVar.L = i3;
                                        long currentTimeMillis = System.currentTimeMillis();
                                        if (nnbVar.M == null || Math.abs(currentTimeMillis - nnbVar.O) > 360) {
                                            nnbVar.O = currentTimeMillis;
                                            G0 = bm.G0();
                                        } else {
                                            nnbVar.O = currentTimeMillis;
                                            G0 = nnbVar.M;
                                        }
                                        String[] strArr = G0;
                                        String[] strArr2 = nnbVar.M;
                                        if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                            dy6.d0(i).O(strArr, false);
                                        }
                                        nnbVar.M = strArr;
                                        Runnable runnable2 = nnbVar.N;
                                        if (runnable2 != null) {
                                            bm.r(runnable2);
                                            nnbVar.N = null;
                                        }
                                        nnbVar.N = new wka((FrameLayout) nnbVar, (Object) strArr, (Object) substring2, i3, (byte) 9);
                                        ArrayList arrayList5 = nnbVar.x;
                                        if (arrayList5 == null || arrayList5.isEmpty()) {
                                            bm.g3(nnbVar.N, 600L);
                                        } else {
                                            nnbVar.N.run();
                                        }
                                    } else {
                                        nnbVar.w = false;
                                        nnbVar.b();
                                        nnbVar.d.setVisibility(0);
                                        nnbVar.a0 = bm.M(10.0f);
                                        nnbVar.d.invalidate();
                                    }
                                    rcb rcbVar3 = nnbVar.d;
                                    if (rcbVar3 != null) {
                                        rcbVar3.invalidate();
                                        break;
                                    }
                                }
                            }
                            Runnable runnable3 = nnbVar.N;
                            if (runnable3 != null) {
                                bm.r(runnable3);
                                nnbVar.N = null;
                            }
                            nnbVar.s = false;
                            rcb rcbVar4 = nnbVar.d;
                            if (rcbVar4 != null) {
                                rcbVar4.invalidate();
                                break;
                            }
                        } else {
                            nnbVar.s = false;
                            rcb rcbVar5 = nnbVar.d;
                            if (rcbVar5 != null) {
                                rcbVar5.invalidate();
                                break;
                            }
                        }
                    } else {
                        nnbVar.s = false;
                        rcb rcbVar6 = nnbVar.d;
                        if (rcbVar6 != null) {
                            rcbVar6.invalidate();
                            break;
                        }
                    }
                } else {
                    nnbVar.s = false;
                    nnbVar.w = true;
                    rcb rcbVar7 = nnbVar.d;
                    if (rcbVar7 != null) {
                        rcbVar7.invalidate();
                        break;
                    }
                }
                break;
            case 26:
                yob yobVar = (yob) obj;
                yobVar.L = null;
                yobVar.b();
                break;
            case 27:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                break;
            case 28:
                gqb gqbVar = (gqb) obj;
                cta ctaVar = gqbVar.V;
                if (ctaVar != null && gqbVar.b0 != -1) {
                    ctaVar.a();
                    break;
                }
                break;
            default:
                rsb rsbVar = (rsb) obj;
                j37 j37Var = rsbVar.b;
                int i4 = njc.t0;
                rsbVar.c = i4;
                rsbVar.d = bm.d1(xi7.s1(i4).Z3, "auto_lastSelectedDialog", 0L);
                rsbVar.e = false;
                rsbVar.f = false;
                rsbVar.g.clear();
                rsbVar.h.b();
                rsbVar.i.b();
                rsbVar.j.b();
                rsbVar.k.b();
                rsbVar.l.b();
                try {
                    j37Var.u0(null);
                    ((w27) j37Var.b).a.setQueueTitle(null);
                    break;
                } catch (Throwable unused2) {
                    return;
                }
        }
    }

    public /* synthetic */ n7b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
