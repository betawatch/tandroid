// default package

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vya b;

    public /* synthetic */ kya(vya vyaVar, byte b) {
        this.a = b;
        this.b = vyaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        tya tyaVar;
        byte b = this.a;
        boolean z = true;
        vya vyaVar = this.b;
        switch (b) {
            case 0:
                if (vyaVar.Q.getAlpha() >= 1.0f) {
                    vyaVar.h0.run();
                    break;
                }
                break;
            case 1:
                if (vyaVar.Q.getAlpha() >= 1.0f) {
                    vyaVar.h0.run();
                    break;
                }
                break;
            case 2:
                vyaVar.b((lya) view);
                break;
            case 3:
                vyaVar.b((lya) view);
                break;
            case 4:
                vya vyaVar2 = this.b;
                LinearLayout linearLayout = vyaVar2.H;
                tya[] tyaVarArr = vyaVar2.n;
                if (vyaVar2.getAlpha() >= 1.0f && !vyaVar2.i0) {
                    if (vyaVar2.k0) {
                        vyaVar2.a(vyaVar2.a0, vyaVar2.b0, vyaVar2.c0, vyaVar2.d0);
                        break;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (tya tyaVar2 : tyaVarArr) {
                            if (tyaVar2 != null) {
                                TL_stars.StarGift starGift = tyaVar2.h;
                                if ((starGift != null ? starGift : null) != null) {
                                    if (starGift == null) {
                                        starGift = null;
                                    }
                                    arrayList.add(starGift);
                                }
                            }
                        }
                        if (!arrayList.isEmpty() && vyaVar2.f0 != null) {
                            TextView textView = vyaVar2.L;
                            vyaVar2.i0 = true;
                            vyaVar2.k0 = false;
                            lj5 lj5Var = vyaVar2.U;
                            if (lj5Var != null) {
                                lj5Var.f(true);
                                vyaVar2.U = null;
                            }
                            textView.setText("");
                            vyaVar2.M.setText(ve6.a0(null, null, 2131749714, bc.I0(vyaVar2.getGiftsSuccessChance())));
                            for (int i = 0; i < tyaVarArr.length; i++) {
                                tya tyaVar3 = tyaVarArr[i];
                                if (tyaVar3 != null) {
                                    tyaVar3.setClickable(false);
                                    tya tyaVar4 = tyaVarArr[i];
                                    TL_stars.StarGift starGift2 = tyaVar4.h;
                                    if (starGift2 == null) {
                                        starGift2 = null;
                                    }
                                    if (starGift2 == null) {
                                        tyaVar4.animate().alpha(0.0f).start();
                                    }
                                }
                            }
                            int i2 = 0;
                            while (true) {
                                if (i2 < tyaVarArr.length) {
                                    tya tyaVar5 = tyaVarArr[i2];
                                    if (tyaVar5 != null) {
                                        TL_stars.StarGift starGift3 = tyaVar5.h;
                                        if ((starGift3 != null ? starGift3 : null) != null) {
                                            if (starGift3 == null) {
                                                starGift3 = null;
                                            }
                                            textView.setText(starGift3.title + " #" + ve6.E(starGift3.num, ','));
                                        }
                                    }
                                    i2++;
                                }
                            }
                            vyaVar2.R.animate().alpha(0.0f).start();
                            linearLayout.animate().alpha(0.0f).start();
                            vyaVar2.S.animate().alpha(1.0f).start();
                            vyaVar2.Q.animate().alpha(0.25f).start();
                            vyaVar2.K.d();
                            ArrayList arrayList2 = new ArrayList();
                            for (tya tyaVar6 : tyaVarArr) {
                                TL_stars.StarGift starGift4 = tyaVar6.h;
                                if ((starGift4 != null ? starGift4 : null) != null) {
                                    if (starGift4 == null) {
                                        starGift4 = null;
                                    }
                                    arrayList2.add(starGift4);
                                }
                            }
                            vyaVar2.f0.a(arrayList2, new td7(vyaVar2, arrayList2, (byte) 12), new hoa(vyaVar2, (byte) 8));
                            break;
                        } else {
                            gl.C3(linearLayout);
                            break;
                        }
                    }
                }
                break;
            default:
                tya tyaVar7 = (tya) view;
                TL_stars.StarGift starGift5 = tyaVar7.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null && !tyaVar7.n) {
                    tyaVar7.a(null, true);
                    vyaVar.d(true);
                    break;
                } else {
                    int i3 = 0;
                    while (true) {
                        tya[] tyaVarArr2 = vyaVar.n;
                        if (i3 < tyaVarArr2.length && (tyaVar = tyaVarArr2[i3]) != view) {
                            if (tyaVar != null) {
                                TL_stars.StarGift starGift6 = tyaVar.h;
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
                    vyaVar.g0.a(new yv9(vyaVar, tyaVar7, (byte) 11), Boolean.valueOf(z));
                    break;
                }
                break;
        }
    }
}
