// default package

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wya b;

    public /* synthetic */ lya(wya wyaVar, byte b) {
        this.a = b;
        this.b = wyaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        uya uyaVar;
        byte b = this.a;
        boolean z = true;
        wya wyaVar = this.b;
        switch (b) {
            case 0:
                if (wyaVar.Q.getAlpha() >= 1.0f) {
                    wyaVar.h0.run();
                    break;
                }
                break;
            case 1:
                if (wyaVar.Q.getAlpha() >= 1.0f) {
                    wyaVar.h0.run();
                    break;
                }
                break;
            case 2:
                wyaVar.b((mya) view);
                break;
            case 3:
                wyaVar.b((mya) view);
                break;
            case 4:
                wya wyaVar2 = this.b;
                LinearLayout linearLayout = wyaVar2.H;
                uya[] uyaVarArr = wyaVar2.n;
                if (wyaVar2.getAlpha() >= 1.0f && !wyaVar2.i0) {
                    if (wyaVar2.k0) {
                        wyaVar2.a(wyaVar2.a0, wyaVar2.b0, wyaVar2.c0, wyaVar2.d0);
                        break;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (uya uyaVar2 : uyaVarArr) {
                            if (uyaVar2 != null) {
                                TL_stars.StarGift starGift = uyaVar2.h;
                                if ((starGift != null ? starGift : null) != null) {
                                    if (starGift == null) {
                                        starGift = null;
                                    }
                                    arrayList.add(starGift);
                                }
                            }
                        }
                        if (!arrayList.isEmpty() && wyaVar2.f0 != null) {
                            TextView textView = wyaVar2.L;
                            wyaVar2.i0 = true;
                            wyaVar2.k0 = false;
                            kj5 kj5Var = wyaVar2.U;
                            if (kj5Var != null) {
                                kj5Var.f(true);
                                wyaVar2.U = null;
                            }
                            textView.setText("");
                            wyaVar2.M.setText(ue6.a0(null, null, 2131749714, bc.J0(wyaVar2.getGiftsSuccessChance())));
                            for (int i = 0; i < uyaVarArr.length; i++) {
                                uya uyaVar3 = uyaVarArr[i];
                                if (uyaVar3 != null) {
                                    uyaVar3.setClickable(false);
                                    uya uyaVar4 = uyaVarArr[i];
                                    TL_stars.StarGift starGift2 = uyaVar4.h;
                                    if (starGift2 == null) {
                                        starGift2 = null;
                                    }
                                    if (starGift2 == null) {
                                        uyaVar4.animate().alpha(0.0f).start();
                                    }
                                }
                            }
                            int i2 = 0;
                            while (true) {
                                if (i2 < uyaVarArr.length) {
                                    uya uyaVar5 = uyaVarArr[i2];
                                    if (uyaVar5 != null) {
                                        TL_stars.StarGift starGift3 = uyaVar5.h;
                                        if ((starGift3 != null ? starGift3 : null) != null) {
                                            if (starGift3 == null) {
                                                starGift3 = null;
                                            }
                                            textView.setText(starGift3.title + " #" + ue6.E(starGift3.num, ','));
                                        }
                                    }
                                    i2++;
                                }
                            }
                            wyaVar2.R.animate().alpha(0.0f).start();
                            linearLayout.animate().alpha(0.0f).start();
                            wyaVar2.S.animate().alpha(1.0f).start();
                            wyaVar2.Q.animate().alpha(0.25f).start();
                            wyaVar2.K.d();
                            ArrayList arrayList2 = new ArrayList();
                            for (uya uyaVar6 : uyaVarArr) {
                                TL_stars.StarGift starGift4 = uyaVar6.h;
                                if ((starGift4 != null ? starGift4 : null) != null) {
                                    if (starGift4 == null) {
                                        starGift4 = null;
                                    }
                                    arrayList2.add(starGift4);
                                }
                            }
                            wyaVar2.f0.a(arrayList2, new td7(wyaVar2, arrayList2, (byte) 12), new ona(wyaVar2, (byte) 10));
                            break;
                        } else {
                            gl.C3(linearLayout);
                            break;
                        }
                    }
                }
                break;
            default:
                uya uyaVar7 = (uya) view;
                TL_stars.StarGift starGift5 = uyaVar7.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null && !uyaVar7.n) {
                    uyaVar7.a(null, true);
                    wyaVar.d(true);
                    break;
                } else {
                    int i3 = 0;
                    while (true) {
                        uya[] uyaVarArr2 = wyaVar.n;
                        if (i3 < uyaVarArr2.length && (uyaVar = uyaVarArr2[i3]) != view) {
                            if (uyaVar != null) {
                                TL_stars.StarGift starGift6 = uyaVar.h;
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
                    wyaVar.g0.a(new zv9(wyaVar, uyaVar7, (byte) 11), Boolean.valueOf(z));
                    break;
                }
                break;
        }
    }
}
