// default package

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eza implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pza b;

    public /* synthetic */ eza(pza pzaVar, byte b) {
        this.a = b;
        this.b = pzaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nza nzaVar;
        byte b = this.a;
        boolean z = true;
        pza pzaVar = this.b;
        switch (b) {
            case 0:
                if (pzaVar.Q.getAlpha() >= 1.0f) {
                    pzaVar.h0.run();
                    break;
                }
                break;
            case 1:
                if (pzaVar.Q.getAlpha() >= 1.0f) {
                    pzaVar.h0.run();
                    break;
                }
                break;
            case 2:
                pzaVar.b((fza) view);
                break;
            case 3:
                pzaVar.b((fza) view);
                break;
            case 4:
                pza pzaVar2 = this.b;
                LinearLayout linearLayout = pzaVar2.H;
                nza[] nzaVarArr = pzaVar2.n;
                if (pzaVar2.getAlpha() >= 1.0f && !pzaVar2.i0) {
                    if (pzaVar2.k0) {
                        pzaVar2.a(pzaVar2.a0, pzaVar2.b0, pzaVar2.c0, pzaVar2.d0);
                        break;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (nza nzaVar2 : nzaVarArr) {
                            if (nzaVar2 != null) {
                                TL_stars.StarGift starGift = nzaVar2.h;
                                if ((starGift != null ? starGift : null) != null) {
                                    if (starGift == null) {
                                        starGift = null;
                                    }
                                    arrayList.add(starGift);
                                }
                            }
                        }
                        if (!arrayList.isEmpty() && pzaVar2.f0 != null) {
                            TextView textView = pzaVar2.L;
                            pzaVar2.i0 = true;
                            pzaVar2.k0 = false;
                            gk5 gk5Var = pzaVar2.U;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                                pzaVar2.U = null;
                            }
                            textView.setText("");
                            pzaVar2.M.setText(qf6.a0(null, null, 2131749714, cc.J0(pzaVar2.getGiftsSuccessChance())));
                            for (int i = 0; i < nzaVarArr.length; i++) {
                                nza nzaVar3 = nzaVarArr[i];
                                if (nzaVar3 != null) {
                                    nzaVar3.setClickable(false);
                                    nza nzaVar4 = nzaVarArr[i];
                                    TL_stars.StarGift starGift2 = nzaVar4.h;
                                    if (starGift2 == null) {
                                        starGift2 = null;
                                    }
                                    if (starGift2 == null) {
                                        nzaVar4.animate().alpha(0.0f).start();
                                    }
                                }
                            }
                            int i2 = 0;
                            while (true) {
                                if (i2 < nzaVarArr.length) {
                                    nza nzaVar5 = nzaVarArr[i2];
                                    if (nzaVar5 != null) {
                                        TL_stars.StarGift starGift3 = nzaVar5.h;
                                        if ((starGift3 != null ? starGift3 : null) != null) {
                                            if (starGift3 == null) {
                                                starGift3 = null;
                                            }
                                            textView.setText(starGift3.title + " #" + qf6.E(starGift3.num, ','));
                                        }
                                    }
                                    i2++;
                                }
                            }
                            pzaVar2.R.animate().alpha(0.0f).start();
                            linearLayout.animate().alpha(0.0f).start();
                            pzaVar2.S.animate().alpha(1.0f).start();
                            pzaVar2.Q.animate().alpha(0.25f).start();
                            pzaVar2.K.d();
                            ArrayList arrayList2 = new ArrayList();
                            for (nza nzaVar6 : nzaVarArr) {
                                TL_stars.StarGift starGift4 = nzaVar6.h;
                                if ((starGift4 != null ? starGift4 : null) != null) {
                                    if (starGift4 == null) {
                                        starGift4 = null;
                                    }
                                    arrayList2.add(starGift4);
                                }
                            }
                            pzaVar2.f0.a(arrayList2, new ne7(pzaVar2, arrayList2, (byte) 12), new doa(pzaVar2, (byte) 9));
                            break;
                        } else {
                            pl.D3(linearLayout);
                            break;
                        }
                    }
                }
                break;
            default:
                nza nzaVar7 = (nza) view;
                TL_stars.StarGift starGift5 = nzaVar7.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null && !nzaVar7.n) {
                    nzaVar7.a(null, true);
                    pzaVar.d(true);
                    break;
                } else {
                    int i3 = 0;
                    while (true) {
                        nza[] nzaVarArr2 = pzaVar.n;
                        if (i3 < nzaVarArr2.length && (nzaVar = nzaVarArr2[i3]) != view) {
                            if (nzaVar != null) {
                                TL_stars.StarGift starGift6 = nzaVar.h;
                                if (starGift6 == null) {
                                    starGift6 = null;
                                }
                                if (starGift6 != null) {
                                    z = false;
                                }
                            }
                            i3++;
                        }
                    }
                    pzaVar.g0.a(new pw9(pzaVar, nzaVar7, (byte) 11), Boolean.valueOf(z));
                    break;
                }
                break;
        }
    }
}
