// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u8b(qz3 qz3Var, int i) {
        this.a = (byte) 4;
        this.b = qz3Var;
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
                v11.u(((v8b) obj).getContext(), fi6.M0(2131744526, null));
                break;
            case 1:
                v11.u(((w8b) obj).getContext(), fi6.M0(2131744526, null));
                break;
            case 2:
                pbb pbbVar = (pbb) obj;
                pbbVar.n0.a(pbbVar.k0.f0, pbbVar.l0.isAttachedToWindow());
                break;
            case 3:
                ybb ybbVar = (ybb) obj;
                if (ybbVar.isShowing()) {
                    ybbVar.z0(true);
                    break;
                }
                break;
            case 4:
                ((qz3) obj).p0(0);
                break;
            case 5:
                jcb jcbVar = (jcb) obj;
                if (!jcbVar.x) {
                    jcbVar.E = 0.0f;
                    break;
                }
                break;
            case 6:
                my6.d0(wkc.t0).d(2, null, ((ddb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                break;
            case 7:
                ((web) obj).b();
                break;
            case 8:
                xt3 xt3Var = (xt3) obj;
                xt3Var.c(xt3Var.b);
                xt3Var.c = false;
                break;
            case 9:
                ((cjb) obj).run();
                break;
            case 10:
                jn9 jn9Var = (jn9) obj;
                jn9Var.c();
                jn9Var.a(true);
                break;
            case 11:
                ((cfb) obj).a(null);
                break;
            case 12:
                ((kgb) obj).K();
                break;
            case 13:
                rgb rgbVar = (rgb) obj;
                ArrayList arrayList3 = rgbVar.c;
                if (arrayList3 != null) {
                    rgbVar.a.a1 = arrayList3;
                }
                bf8 bf8Var = rgbVar.a;
                long j = rgbVar.b;
                if (bf8Var.c1 != j || bf8Var.a1 != null) {
                    bf8Var.c1 = j;
                    bf8Var.b1();
                    bf8Var.Z0();
                    bf8Var.W0(true);
                    TL_stories.PeerStories peerStories = bf8Var.k0.Q0;
                    yfb yfbVar = bf8Var.t1;
                    if (peerStories == null) {
                        TL_stories.PeerStories x = yfbVar.x(j);
                        if (x == null) {
                            x = yfbVar.y(j);
                            z = true;
                        }
                        yfbVar.U(x, z);
                        break;
                    } else {
                        yfbVar.U(peerStories, true);
                        break;
                    }
                }
                break;
            case 14:
                ((ad6) obj).e(true);
                break;
            case 15:
                ((ohb) obj).requestLayout();
                break;
            case 16:
                oib oibVar = (oib) obj;
                sm5 sm5Var = oibVar.c;
                if (sm5Var != null) {
                    sm5Var.f(true);
                    oibVar.c = null;
                }
                oibVar.b(false);
                break;
            case 17:
                mib mibVar = (mib) obj;
                if (mibVar.w) {
                    mibVar.F = true;
                    mibVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    mibVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    mibVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    mibVar.invalidate();
                    break;
                }
                break;
            case 18:
                o61 o61Var = (o61) obj;
                if (o61Var != null) {
                    o61Var.setLoading(false);
                    break;
                }
                break;
            case 19:
                ((ojb) ((vba) obj).n).fullScroll(ov7.N1);
                break;
            case 20:
                mlb mlbVar = (mlb) obj;
                mlbVar.V.onTouchEvent(bm.S());
                mlbVar.U.y(bm.S());
                break;
            case 21:
                nlb nlbVar = (nlb) ((fy4) obj).o0;
                nlbVar.u(true);
                nlbVar.B0.setCameraThumb(nlbVar.z());
                break;
            case 22:
                skb skbVar = (skb) obj;
                nlb nlbVar2 = skbVar.c0;
                if (!nlbVar2.R1 && !nlbVar2.Q1 && nlbVar2.C0 != null && nlbVar2.g0 == 0 && nlbVar2.n1 != null) {
                    String M0 = fi6.M0(skbVar.isFrontface() ? 2131744270 : 2131744269, null);
                    sm5 sm5Var2 = nlbVar2.n1;
                    sm5Var2.h = sm5.a(M0, sm5Var2.getTextPaint());
                    nlbVar2.n1.u(M0);
                    nlbVar2.n1.w();
                    ij7.e1().edit().putInt("storysvddualhint", ij7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    break;
                }
                break;
            case 23:
                ((mf0) obj).setVisibility(8);
                break;
            case 24:
                gmb gmbVar = ((plb) obj).b;
                try {
                    ulb ulbVar = gmbVar.s;
                    if (ulbVar != null) {
                        if (gmbVar.b) {
                            bm.E2(ulbVar);
                        } else {
                            gmbVar.n.removeView(ulbVar);
                        }
                        gmbVar.s = null;
                        gmbVar.q();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 25:
                ((ulb) obj).j0.O(true);
                break;
            case 26:
                uob uobVar = (uob) obj;
                int i = uobVar.a;
                uobVar.I = null;
                sob sobVar = uobVar.c;
                if (sobVar != null && sobVar.getEditField() != null && uobVar.c.getFieldText() != null) {
                    if (!uobVar.c.a()) {
                        int selectionStart = uobVar.c.getEditField().getSelectionStart();
                        int selectionEnd = uobVar.c.getEditField().getSelectionEnd();
                        if (selectionStart == selectionEnd) {
                            CharSequence fieldText = uobVar.c.getFieldText();
                            boolean z2 = fieldText instanceof Spanned;
                            ly3[] ly3VarArr = z2 ? (ly3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, ly3.class) : null;
                            if (ly3VarArr != null && ly3VarArr.length > 0 && doa.E && wkc.h(i).p()) {
                                ly3 ly3Var = ly3VarArr[ly3VarArr.length - 1];
                                if (ly3Var != null) {
                                    Spanned spanned = (Spanned) fieldText;
                                    int spanStart = spanned.getSpanStart(ly3Var);
                                    int spanEnd = spanned.getSpanEnd(ly3Var);
                                    if (selectionStart == spanEnd) {
                                        String substring = fieldText.toString().substring(spanStart, spanEnd);
                                        uobVar.s = true;
                                        uobVar.b();
                                        uobVar.W = ly3Var;
                                        uobVar.c0 = null;
                                        uobVar.b0 = null;
                                        String str = uobVar.K;
                                        if (str == null || uobVar.J != 2 || !str.equals(substring) || uobVar.y || (arrayList2 = uobVar.x) == null || arrayList2.isEmpty()) {
                                            int i2 = uobVar.L + 1;
                                            uobVar.L = i2;
                                            Runnable runnable = uobVar.N;
                                            if (runnable != null) {
                                                bm.r(runnable);
                                            }
                                            uobVar.N = new i09((Object) uobVar, (Object) substring, i2, (byte) 25);
                                            ArrayList arrayList4 = uobVar.x;
                                            if (arrayList4 == null || arrayList4.isEmpty()) {
                                                bm.g3(uobVar.N, 600L);
                                            } else {
                                                uobVar.N.run();
                                            }
                                        } else {
                                            uobVar.w = false;
                                            uobVar.b();
                                            bib bibVar = uobVar.d;
                                            if (bibVar != null) {
                                                bibVar.setVisibility(0);
                                                uobVar.d.invalidate();
                                            }
                                        }
                                        bib bibVar2 = uobVar.d;
                                        if (bibVar2 != null) {
                                            bibVar2.invalidate();
                                            break;
                                        }
                                    }
                                }
                            } else {
                                bn[] bnVarArr = z2 ? (bn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, bn.class) : null;
                                if ((bnVarArr == null || bnVarArr.length == 0) && selectionEnd < 52) {
                                    uobVar.s = true;
                                    uobVar.b();
                                    uobVar.W = null;
                                    String substring2 = fieldText.toString().substring(0, selectionEnd);
                                    String str2 = uobVar.K;
                                    if (str2 == null || uobVar.J != 1 || !str2.equals(substring2) || uobVar.y || (arrayList = uobVar.x) == null || arrayList.isEmpty()) {
                                        int i3 = uobVar.L + 1;
                                        uobVar.L = i3;
                                        long currentTimeMillis = System.currentTimeMillis();
                                        if (uobVar.M == null || Math.abs(currentTimeMillis - uobVar.O) > 360) {
                                            uobVar.O = currentTimeMillis;
                                            G0 = bm.G0();
                                        } else {
                                            uobVar.O = currentTimeMillis;
                                            G0 = uobVar.M;
                                        }
                                        String[] strArr = G0;
                                        String[] strArr2 = uobVar.M;
                                        if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                            my6.d0(i).O(strArr, false);
                                        }
                                        uobVar.M = strArr;
                                        Runnable runnable2 = uobVar.N;
                                        if (runnable2 != null) {
                                            bm.r(runnable2);
                                            uobVar.N = null;
                                        }
                                        uobVar.N = new mla((Object) uobVar, (Object) strArr, (Object) substring2, i3, (byte) 10);
                                        ArrayList arrayList5 = uobVar.x;
                                        if (arrayList5 == null || arrayList5.isEmpty()) {
                                            bm.g3(uobVar.N, 600L);
                                        } else {
                                            uobVar.N.run();
                                        }
                                    } else {
                                        uobVar.w = false;
                                        uobVar.b();
                                        uobVar.d.setVisibility(0);
                                        uobVar.a0 = bm.M(10.0f);
                                        uobVar.d.invalidate();
                                    }
                                    bib bibVar3 = uobVar.d;
                                    if (bibVar3 != null) {
                                        bibVar3.invalidate();
                                        break;
                                    }
                                }
                            }
                            Runnable runnable3 = uobVar.N;
                            if (runnable3 != null) {
                                bm.r(runnable3);
                                uobVar.N = null;
                            }
                            uobVar.s = false;
                            bib bibVar4 = uobVar.d;
                            if (bibVar4 != null) {
                                bibVar4.invalidate();
                                break;
                            }
                        } else {
                            uobVar.s = false;
                            bib bibVar5 = uobVar.d;
                            if (bibVar5 != null) {
                                bibVar5.invalidate();
                                break;
                            }
                        }
                    } else {
                        uobVar.s = false;
                        bib bibVar6 = uobVar.d;
                        if (bibVar6 != null) {
                            bibVar6.invalidate();
                            break;
                        }
                    }
                } else {
                    uobVar.s = false;
                    uobVar.w = true;
                    bib bibVar7 = uobVar.d;
                    if (bibVar7 != null) {
                        bibVar7.invalidate();
                        break;
                    }
                }
                break;
            case 27:
                fqb fqbVar = (fqb) obj;
                fqbVar.L = null;
                fqbVar.b();
                break;
            case 28:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                break;
            default:
                nrb nrbVar = (nrb) obj;
                eua euaVar = nrbVar.V;
                if (euaVar != null && nrbVar.b0 != -1) {
                    euaVar.a();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ u8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
