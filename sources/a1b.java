// default package

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class a1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l1b b;

    public /* synthetic */ a1b(l1b l1bVar, byte b) {
        this.a = b;
        this.b = l1bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j1b j1bVar;
        byte b = this.a;
        boolean z = true;
        l1b l1bVar = this.b;
        switch (b) {
            case 0:
                if (l1bVar.Q.getAlpha() >= 1.0f) {
                    l1bVar.h0.run();
                    break;
                }
                break;
            case 1:
                if (l1bVar.Q.getAlpha() >= 1.0f) {
                    l1bVar.h0.run();
                    break;
                }
                break;
            case 2:
                l1bVar.b((b1b) view);
                break;
            case 3:
                l1bVar.b((b1b) view);
                break;
            case 4:
                l1b l1bVar2 = this.b;
                LinearLayout linearLayout = l1bVar2.H;
                j1b[] j1bVarArr = l1bVar2.n;
                if (l1bVar2.getAlpha() >= 1.0f && !l1bVar2.i0) {
                    if (l1bVar2.k0) {
                        l1bVar2.a(l1bVar2.a0, l1bVar2.b0, l1bVar2.c0, l1bVar2.d0);
                        break;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (j1b j1bVar2 : j1bVarArr) {
                            if (j1bVar2 != null) {
                                TL_stars.StarGift starGift = j1bVar2.h;
                                if ((starGift != null ? starGift : null) != null) {
                                    if (starGift == null) {
                                        starGift = null;
                                    }
                                    arrayList.add(starGift);
                                }
                            }
                        }
                        if (!arrayList.isEmpty() && l1bVar2.f0 != null) {
                            TextView textView = l1bVar2.L;
                            l1bVar2.i0 = true;
                            l1bVar2.k0 = false;
                            uk5 uk5Var = l1bVar2.U;
                            if (uk5Var != null) {
                                uk5Var.f(true);
                                l1bVar2.U = null;
                            }
                            textView.setText("");
                            l1bVar2.M.setText(fg6.a0(null, null, 2131749715, ec.J0(l1bVar2.getGiftsSuccessChance())));
                            for (int i = 0; i < j1bVarArr.length; i++) {
                                j1b j1bVar3 = j1bVarArr[i];
                                if (j1bVar3 != null) {
                                    j1bVar3.setClickable(false);
                                    j1b j1bVar4 = j1bVarArr[i];
                                    TL_stars.StarGift starGift2 = j1bVar4.h;
                                    if (starGift2 == null) {
                                        starGift2 = null;
                                    }
                                    if (starGift2 == null) {
                                        j1bVar4.animate().alpha(0.0f).start();
                                    }
                                }
                            }
                            int i2 = 0;
                            while (true) {
                                if (i2 < j1bVarArr.length) {
                                    j1b j1bVar5 = j1bVarArr[i2];
                                    if (j1bVar5 != null) {
                                        TL_stars.StarGift starGift3 = j1bVar5.h;
                                        if ((starGift3 != null ? starGift3 : null) != null) {
                                            if (starGift3 == null) {
                                                starGift3 = null;
                                            }
                                            textView.setText(starGift3.title + " #" + fg6.E(starGift3.num, ','));
                                        }
                                    }
                                    i2++;
                                }
                            }
                            l1bVar2.R.animate().alpha(0.0f).start();
                            linearLayout.animate().alpha(0.0f).start();
                            l1bVar2.S.animate().alpha(1.0f).start();
                            l1bVar2.Q.animate().alpha(0.25f).start();
                            l1bVar2.K.d();
                            ArrayList arrayList2 = new ArrayList();
                            for (j1b j1bVar6 : j1bVarArr) {
                                TL_stars.StarGift starGift4 = j1bVar6.h;
                                if ((starGift4 != null ? starGift4 : null) != null) {
                                    if (starGift4 == null) {
                                        starGift4 = null;
                                    }
                                    arrayList2.add(starGift4);
                                }
                            }
                            l1bVar2.f0.a(arrayList2, new ff7(l1bVar2, arrayList2, (byte) 12), new kna(l1bVar2, (byte) 14));
                            break;
                        } else {
                            ul.D3(linearLayout);
                            break;
                        }
                    }
                }
                break;
            default:
                j1b j1bVar7 = (j1b) view;
                TL_stars.StarGift starGift5 = j1bVar7.h;
                if (starGift5 == null) {
                    starGift5 = null;
                }
                if (starGift5 != null && !j1bVar7.n) {
                    j1bVar7.a(null, true);
                    l1bVar.d(true);
                    break;
                } else {
                    int i3 = 0;
                    while (true) {
                        j1b[] j1bVarArr2 = l1bVar.n;
                        if (i3 < j1bVarArr2.length && (j1bVar = j1bVarArr2[i3]) != view) {
                            if (j1bVar != null) {
                                TL_stars.StarGift starGift6 = j1bVar.h;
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
                    l1bVar.g0.a(new iy9(l1bVar, j1bVar7, (byte) 11), Boolean.valueOf(z));
                    break;
                }
                break;
        }
    }
}
