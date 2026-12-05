// default package

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r0b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1b b;

    public /* synthetic */ r0b(c1b c1bVar, byte b) {
        this.a = b;
        this.b = c1bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a1b a1bVar;
        byte b = this.a;
        boolean z = true;
        c1b c1bVar = this.b;
        switch (b) {
            case 0:
                if (c1bVar.Q.getAlpha() >= 1.0f) {
                    c1bVar.h0.run();
                    break;
                }
                break;
            case 1:
                if (c1bVar.Q.getAlpha() >= 1.0f) {
                    c1bVar.h0.run();
                    break;
                }
                break;
            case 2:
                c1bVar.b((s0b) view);
                break;
            case 3:
                c1bVar.b((s0b) view);
                break;
            case 4:
                c1b c1bVar2 = this.b;
                LinearLayout linearLayout = c1bVar2.H;
                a1b[] a1bVarArr = c1bVar2.n;
                if (c1bVar2.getAlpha() >= 1.0f && !c1bVar2.i0) {
                    if (c1bVar2.k0) {
                        c1bVar2.a(c1bVar2.a0, c1bVar2.b0, c1bVar2.c0, c1bVar2.d0);
                        break;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (a1b a1bVar2 : a1bVarArr) {
                            if (a1bVar2 != null) {
                                TL_stars.StarGift starGift = a1bVar2.h;
                                if ((starGift != null ? starGift : null) != null) {
                                    if (starGift == null) {
                                        starGift = null;
                                    }
                                    arrayList.add(starGift);
                                }
                            }
                        }
                        if (!arrayList.isEmpty() && c1bVar2.f0 != null) {
                            TextView textView = c1bVar2.L;
                            c1bVar2.i0 = true;
                            c1bVar2.k0 = false;
                            ok5 ok5Var = c1bVar2.U;
                            if (ok5Var != null) {
                                ok5Var.f(true);
                                c1bVar2.U = null;
                            }
                            textView.setText("");
                            c1bVar2.M.setText(ag6.a0(null, null, 2131749714, cc.J0(c1bVar2.getGiftsSuccessChance())));
                            for (int i = 0; i < a1bVarArr.length; i++) {
                                a1b a1bVar3 = a1bVarArr[i];
                                if (a1bVar3 != null) {
                                    a1bVar3.setClickable(false);
                                    a1b a1bVar4 = a1bVarArr[i];
                                    TL_stars.StarGift starGift2 = a1bVar4.h;
                                    if (starGift2 == null) {
                                        starGift2 = null;
                                    }
                                    if (starGift2 == null) {
                                        a1bVar4.animate().alpha(0.0f).start();
                                    }
                                }
                            }
                            int i2 = 0;
                            while (true) {
                                if (i2 < a1bVarArr.length) {
                                    a1b a1bVar5 = a1bVarArr[i2];
                                    if (a1bVar5 != null) {
                                        TL_stars.StarGift starGift3 = a1bVar5.h;
                                        if ((starGift3 != null ? starGift3 : null) != null) {
                                            if (starGift3 == null) {
                                                starGift3 = null;
                                            }
                                            textView.setText(starGift3.title + " #" + ag6.E(starGift3.num, ','));
                                        }
                                    }
                                    i2++;
                                }
                            }
                            c1bVar2.R.animate().alpha(0.0f).start();
                            linearLayout.animate().alpha(0.0f).start();
                            c1bVar2.S.animate().alpha(1.0f).start();
                            c1bVar2.Q.animate().alpha(0.25f).start();
                            c1bVar2.K.d();
                            ArrayList arrayList2 = new ArrayList();
                            for (a1b a1bVar6 : a1bVarArr) {
                                TL_stars.StarGift starGift4 = a1bVar6.h;
                                if ((starGift4 != null ? starGift4 : null) != null) {
                                    if (starGift4 == null) {
                                        starGift4 = null;
                                    }
                                    arrayList2.add(starGift4);
                                }
                            }
                            c1bVar2.f0.a(arrayList2, new xe7(c1bVar2, arrayList2, (byte) 12), new yma(c1bVar2, (byte) 14));
                            break;
                        } else {
                            pl.D3(linearLayout);
                            break;
                        }
                    }
                }
                break;
            default:
                a1b a1bVar7 = (a1b) view;
                TL_stars.StarGift starGift5 = a1bVar7.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null && !a1bVar7.n) {
                    a1bVar7.a(null, true);
                    c1bVar.d(true);
                    break;
                } else {
                    int i3 = 0;
                    while (true) {
                        a1b[] a1bVarArr2 = c1bVar.n;
                        if (i3 < a1bVarArr2.length && (a1bVar = a1bVarArr2[i3]) != view) {
                            if (a1bVar != null) {
                                TL_stars.StarGift starGift6 = a1bVar.h;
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
                    c1bVar.g0.a(new xx9(c1bVar, a1bVar7, (byte) 11), Boolean.valueOf(z));
                    break;
                }
                break;
        }
    }
}
