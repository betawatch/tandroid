// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d83 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d83(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                a83 a83Var = (a83) ((f83) obj).n3.get(z89Var.b());
                int i = a83Var.a;
                if (i != 5) {
                    if (i != 2 || a83Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = z89Var.f;
                if (i2 == 2 || i2 == 0) {
                    break;
                }
            case 2:
                break;
            case 3:
                int i3 = z89Var.f;
                if (i3 != 1 && i3 != 2 && i3 != 4) {
                    break;
                }
                break;
            case 4:
                int i4 = z89Var.f;
                if (i4 != 8 && i4 != 7) {
                    break;
                }
                break;
            case 5:
                int i5 = z89Var.f;
                if (i5 != 4 && i5 != 3 && i5 != 5) {
                    break;
                }
                break;
            case 6:
                break;
            case 7:
                int i6 = z89Var.f;
                if (i6 != 1 && i6 != 2 && i6 != 4 && i6 != 6) {
                    break;
                }
                break;
            case 8:
                int i7 = z89Var.f;
                if (i7 != 0 && i7 != 3) {
                    break;
                }
                break;
            default:
                int i8 = z89Var.f;
                if (i8 != 1 && i8 != 2 && i8 != 4) {
                    break;
                }
                break;
        }
        return false;
    }

    public final d89 F() {
        return ((wf4) this.e).m1.getAdapter();
    }

    @Override // d89
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((f83) obj).n3.size();
            case 1:
                return ((pt) obj).h.size();
            case 2:
                return ((wp0) obj).g0.size();
            case 3:
                return ((e71) obj).c.size();
            case 4:
                return ((wf4) obj).Y1.size();
            case 5:
                return ((x96) obj).s.size();
            case 6:
                return ((o59) obj).d.size();
            case 7:
                return ((SaveToGallerySettingsActivity) obj).s.size();
            case 8:
                return ((n6f) obj).b.size() + 1;
            default:
                return ((q6f) obj).d.size();
        }
    }

    @Override // d89
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((a83) ((f83) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((pt) obj).h;
                if (i < 0 || i >= arrayList.size()) {
                    return 0;
                }
                return ((ot) arrayList.get(i)).a;
            case 2:
                return ((vp0) ((wp0) obj).g0.get(i)).a;
            case 3:
                return ((d71) ((e71) obj).c.get(i)).a;
            case 4:
                return ((ag4) ((wf4) obj).Y1.get(i)).a;
            case 5:
                ArrayList arrayList2 = ((x96) obj).s;
                if (i < 0 || i >= arrayList2.size()) {
                    return 2;
                }
                return ((r96) arrayList2.get(i)).a;
            case 6:
                return ((f59) ((o59) obj).d.get(i)).a;
            case 7:
                return ((xs9) ((SaveToGallerySettingsActivity) obj).s.get(i)).a;
            case 8:
                if (i != b() - 1) {
                    return ((i6f) ((n6f) obj).b.get(i)).a;
                }
                return 2;
            default:
                return ((p6f) ((q6f) obj).d.get(i)).a;
        }
    }

    @Override // d89
    public final void f() {
        switch (this.d) {
            case 4:
                F().f();
                break;
            case 8:
                ((n6f) this.e).c = b();
                super.f();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // d89
    public final void g(int i) {
        switch (this.d) {
            case 4:
                F().g(i + 1);
                break;
            default:
                super.g(i);
                break;
        }
    }

    @Override // d89
    public final void j(int i, int i2) {
        switch (this.d) {
            case 4:
                F().j(i + 1, i2);
                break;
            default:
                super.j(i, i2);
                break;
        }
    }

    @Override // d89
    public final void m(int i, int i2) {
        switch (this.d) {
            case 4:
                F().m(i + 1, i2);
                break;
            default:
                super.m(i, i2);
                break;
        }
    }

    @Override // d89
    public final void o(int i, int i2, Object obj) {
        switch (this.d) {
            case 4:
                F().o(i + 1, i2, obj);
                break;
            default:
                super.o(i, i2, obj);
                break;
        }
    }

    @Override // d89
    public final void p(int i, int i2) {
        switch (this.d) {
            case 4:
                F().p(i + 1, i2);
                break;
            default:
                super.p(i, i2);
                break;
        }
    }

    @Override // d89
    public final void q(int i, int i2) {
        switch (this.d) {
            case 4:
                F().q(i + 1, i2);
                break;
            default:
                super.q(i, i2);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e3  */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        boolean z;
        boolean z2;
        wp0 wp0Var;
        int i2;
        int i3;
        float f;
        CharSequence charSequence;
        boolean z3;
        int i4;
        int i5;
        String M0;
        Boolean bool = null;
        String str = null;
        bool = null;
        switch (this.d) {
            case 0:
                f83 f83Var = (f83) this.e;
                ArrayList arrayList = f83Var.n3;
                int b = z89Var.b();
                View view = z89Var.a;
                a83 a83Var = (a83) arrayList.get(b);
                int i6 = z89Var.f;
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                if (i6 != 4) {
                                    if (i6 != 5) {
                                        if (i6 == 6) {
                                            ((g83) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((wre) view).k(a83Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((bh5) view).setText(a83Var.f);
                                    break;
                                }
                            } else {
                                ((mse) view).setText(a83Var.f);
                                break;
                            }
                        } else {
                            y73 y73Var = (y73) view;
                            int i7 = a83Var.d;
                            int i8 = a83Var.e;
                            int i9 = a83Var.c;
                            CharSequence charSequence2 = a83Var.f;
                            String str2 = a83Var.g;
                            int i10 = i + 1;
                            boolean z4 = i10 < b() && ((a83) arrayList.get(i10)).a == i6;
                            ImageView imageView = y73Var.a;
                            if (i9 == 0) {
                                imageView.setVisibility(8);
                                z = true;
                            } else {
                                imageView.setVisibility(0);
                                boolean o = eve.I.o();
                                z = true;
                                g67 g67Var = new g67((byte) 1);
                                g67Var.b(i7, i8);
                                g67Var.b = o;
                                imageView.setBackground(g67Var);
                                imageView.setImageResource(i9);
                            }
                            y73Var.b.setText(charSequence2);
                            y73Var.d.setText(str2);
                            y73Var.e = z4;
                            y73Var.setWillNotDraw(z4 ^ z);
                            int i11 = a83Var.h;
                            if (i11 >= 0) {
                                e83[] e83VarArr = f83Var.r3;
                                if (i11 >= e83VarArr.length || e83VarArr[i11].c > 0) {
                                    bool = Boolean.valueOf(f83Var.t3[i11]);
                                }
                            }
                            ImageView imageView2 = y73Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(q33.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((h83) view).a.setText(a83Var.f);
                        break;
                    }
                } else {
                    b71 b71Var = (b71) view;
                    if (f83Var.r3 != null) {
                        b71Var.e(f83Var.u3, f83Var.i3, f83Var.s3);
                    }
                    f83Var.i3 = false;
                    break;
                }
                break;
            case 1:
                if (i >= 0 && i < ((pt) this.e).h.size()) {
                    ot otVar = (ot) ((pt) this.e).h.get(i);
                    int i12 = i + 1;
                    boolean z5 = i12 < ((pt) this.e).h.size() && ((ot) ((pt) this.e).h.get(i12)).a == otVar.a;
                    int i13 = z89Var.f;
                    if (i13 != 0) {
                        if (i13 != 2) {
                            if (i13 == 1) {
                                ase aseVar = (ase) z89Var.a;
                                byte b2 = otVar.d;
                                if (b2 == 1) {
                                    z2 = ((pt) this.e).d.keep_archived_unmuted;
                                    aseVar.setCheckBoxIcon(0);
                                } else if (b2 == 4) {
                                    z2 = ((pt) this.e).d.keep_archived_folders;
                                    aseVar.setCheckBoxIcon(0);
                                } else if (b2 == 7) {
                                    pt ptVar = (pt) this.e;
                                    boolean z6 = ptVar.d.archive_and_mute_new_noncontact_peers;
                                    aseVar.setCheckBoxIcon((ptVar.getUserConfig().p() || ((pt) this.e).getMessagesController().r4.d1.f) ? 0 : R.drawable.permission_locked);
                                    z2 = z6;
                                }
                                aseVar.f(otVar.c, z2, z5);
                                break;
                            }
                        } else {
                            mse mseVar = (mse) z89Var.a;
                            if (!TextUtils.isEmpty(otVar.c)) {
                                mseVar.setFixedSize(0);
                                mseVar.setText(otVar.c);
                                break;
                            } else {
                                mseVar.setFixedSize(12);
                                mseVar.setText(null);
                                break;
                            }
                        }
                    } else {
                        ((bh5) z89Var.a).setText(otVar.c);
                        break;
                    }
                }
                break;
            case 2:
                int i14 = z89Var.f;
                if (i14 != 4 && i14 != 14 && i14 != 15) {
                    if (i14 != 1 && i14 != 12 && i14 != 16) {
                        if (i14 != 0) {
                            if (i14 != 5) {
                                if (i14 != 6) {
                                    if (i14 != 9) {
                                        if (i14 != 3) {
                                            if (i14 != 11) {
                                                if (i14 == 13) {
                                                    if (((wp0) this.e).Z.getTag() == null || ((Integer) ((wp0) this.e).Z.getTag()).intValue() != Objects.hash(Integer.valueOf(((wp0) this.e).s0), Integer.valueOf(((wp0) this.e).r0))) {
                                                        wp0 wp0Var2 = (wp0) this.e;
                                                        wp0Var2.Z.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(wp0Var2.s0), Integer.valueOf(((wp0) this.e).r0))));
                                                        ((wp0) this.e).Z.g();
                                                        wp0 wp0Var3 = (wp0) this.e;
                                                        wp0Var3.Z.a(0, md6.G(wp0Var3.s0, "BoostingBoostsCount", new Object[0]), null);
                                                        if (rd7.w1(((wp0) this.e).W).r4.g2.f && (i2 = (wp0Var = (wp0) this.e).r0) > 0 && i2 != wp0Var.s0) {
                                                            wp0Var.Z.a(1, md6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                                                        }
                                                        wp0 wp0Var4 = (wp0) this.e;
                                                        wp0Var4.Z.setInitialTabId(wp0Var4.h0);
                                                        ((wp0) this.e).Z.c();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                dpc dpcVar = ((vp0) ((wp0) this.e).g0.get(i)).e;
                                                k05 k05Var = (k05) z89Var.a;
                                                if (dpcVar instanceof epc) {
                                                    k05Var.e(dpcVar, md6.G(dpcVar.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), md6.G(dpcVar.quantity, "BoostingSubscriptionsCountPlural", md6.G(((epc) dpcVar).months, "PrepaidGiveawayMonths", new Object[0])), !r0.f);
                                                } else if (dpcVar instanceof fpc) {
                                                    fpc fpcVar = (fpc) dpcVar;
                                                    k05Var.e(dpcVar, md6.H(',', "BoostingStarsCountPlural", (int) fpcVar.stars), md6.G(fpcVar.quantity, "AmongWinners", new Object[0]), !r0.f);
                                                }
                                                k05Var.setImage(dpcVar);
                                                k05Var.setAvatarPadding(5);
                                                break;
                                            }
                                        } else {
                                            ((s66) z89Var.a).setLink(((vp0) ((wp0) this.e).g0.get(i)).c);
                                            break;
                                        }
                                    } else {
                                        fl6 fl6Var = (fl6) z89Var.a;
                                        wp0 wp0Var5 = (wp0) this.e;
                                        if (wp0Var5.h0 != 0) {
                                            fl6Var.b(R.drawable.arrow_more, 5, md6.G(wp0Var5.f0, "BoostingShowMoreGifts", new Object[0]), false);
                                            break;
                                        } else {
                                            fl6Var.b(R.drawable.arrow_more, 5, md6.G(wp0Var5.d0, "BoostingShowMoreBoosts", new Object[0]), false);
                                            break;
                                        }
                                    }
                                } else {
                                    mse mseVar2 = (mse) z89Var.a;
                                    mseVar2.setText(((vp0) ((wp0) this.e).g0.get(i)).c);
                                    mseVar2.setTextColor(eve.q1(0.875f, -1));
                                    break;
                                }
                            } else {
                                yfb yfbVar = ((vp0) ((wp0) this.e).g0.get(i)).d;
                                w8d b22 = rd7.w1(((wp0) this.e).W).b2(Long.valueOf(yfbVar.user_id));
                                i05 i05Var = (i05) z89Var.a;
                                int i15 = yfbVar.multiplier;
                                int i16 = yfbVar.expires;
                                i05Var.e(b22, wu2.n(b22), i15 > 1 ? md6.a0("BoostsExpireOn", null, 2131753116, md6.r(i16, false)) : md6.a0("BoostExpireOn", null, 2131753616, md6.r(i16, false)), !((vp0) ((wp0) this.e).g0.get(i)).f);
                                i05Var.setStatus(yfbVar);
                                i05Var.setAvatarPadding(5);
                                break;
                            }
                        } else {
                            oza ozaVar = (oza) z89Var.a;
                            ozaVar.a(Integer.toString(((wp0) this.e).X.level), 0, null, md6.M0(2131753114, null));
                            wp0 wp0Var6 = (wp0) this.e;
                            qzc qzcVar = wp0Var6.X.premium_audience;
                            if (qzcVar != null) {
                                double d = qzcVar.total;
                                if (d != 0.0d) {
                                    ozaVar.a("≈" + ((int) ((wp0) this.e).X.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) qzcVar.part) / ((float) d)) * 100.0f)).concat("%"), md6.M0(lc2.V(((wp0) this.e).m0) ? 2131746462 : 2131746572, null));
                                    ozaVar.a(String.valueOf(((wp0) this.e).X.boosts), 2, null, md6.M0(2131753117, null));
                                    usd usdVar = ((wp0) this.e).X;
                                    ozaVar.a(String.valueOf(Math.max(0, usdVar.next_level_boosts - usdVar.boosts)), 3, null, md6.M0(2131753112, null));
                                    ozaVar.setPadding(pm.M(23.0f), ozaVar.getPaddingTop(), pm.M(23.0f), ozaVar.getPaddingBottom());
                                    break;
                                }
                            }
                            ozaVar.a("~0", 1, "0%", md6.M0(lc2.V(wp0Var6.m0) ? 2131746462 : 2131746572, null));
                            ozaVar.a(String.valueOf(((wp0) this.e).X.boosts), 2, null, md6.M0(2131753117, null));
                            usd usdVar2 = ((wp0) this.e).X;
                            ozaVar.a(String.valueOf(Math.max(0, usdVar2.next_level_boosts - usdVar2.boosts)), 3, null, md6.M0(2131753112, null));
                            ozaVar.setPadding(pm.M(23.0f), ozaVar.getPaddingTop(), pm.M(23.0f), ozaVar.getPaddingBottom());
                        }
                    } else {
                        gl1 gl1Var = (gl1) z89Var.a;
                        gl1Var.setTitle(((vp0) ((wp0) this.e).g0.get(i)).c);
                        gl1Var.c(false);
                        if (z89Var.f == 12) {
                            gl1Var.setPadding(pm.M(3.0f), gl1Var.getPaddingTop(), gl1Var.getPaddingRight(), gl1Var.getPaddingBottom());
                            break;
                        }
                    }
                }
                break;
            case 3:
                e71 e71Var = (e71) this.e;
                ArrayList arrayList2 = e71Var.c;
                if (((d71) arrayList2.get(i)).a == 2) {
                    vhf vhfVar = (vhf) z89Var.a;
                    w61 w61Var = ((d71) arrayList2.get(i)).c;
                    TLObject f2 = e71Var.getMessagesController().f2(w61Var.a);
                    if (f2 instanceof w8d) {
                        w8d w8dVar = (w8d) f2;
                        str = w8dVar.self ? md6.M0(2131745430, null) : wu2.m(0, w8dVar.first_name, w8dVar.last_name);
                    } else if (f2 instanceof jlb) {
                        str = ((jlb) f2).title;
                    }
                    vhfVar.setSelfAsSavedMessages(true);
                    vhfVar.e(f2, str, y61.f(w61Var.b), i == arrayList2.size() - 1 || ((d71) arrayList2.get(i + 1)).a == 2);
                    break;
                }
                break;
            case 4:
                int i17 = z89Var.f;
                View view2 = z89Var.a;
                ArrayList arrayList3 = ((wf4) this.e).Y1;
                ag4 ag4Var = (ag4) arrayList3.get(i);
                int i18 = i + 1;
                boolean z7 = (i18 >= arrayList3.size() || (i3 = ((ag4) arrayList3.get(i18)).a) == 3 || i3 == 6) ? false : true;
                if (i17 != 7) {
                    if (i17 != 6 && i17 != 3) {
                        if (i17 != 0 && i17 == 8) {
                            tf4 tf4Var = (tf4) view2;
                            tf4Var.a.setText(md6.M0(2131751637, null));
                            if (tf4Var.c != z7) {
                                tf4Var.c = z7;
                                tf4Var.setWillNotDraw(!z7);
                                break;
                            }
                        }
                    } else {
                        mse mseVar3 = (mse) view2;
                        if (i17 != 6) {
                            mseVar3.setFixedSize(12);
                            mseVar3.setText("");
                            break;
                        } else {
                            mseVar3.setFixedSize(0);
                            mseVar3.setText(ag4Var.d);
                            break;
                        }
                    }
                } else {
                    ((vf4) view2).c(ag4Var.m, z7);
                    break;
                }
                break;
            case 5:
                ArrayList arrayList4 = ((x96) this.e).s;
                if (i >= 0 && i < arrayList4.size()) {
                    r96 r96Var = (r96) arrayList4.get(i);
                    int i19 = z89Var.f;
                    View view3 = z89Var.a;
                    if (i19 != 0) {
                        if (i19 != 1) {
                            if (i19 != 2) {
                                if (i19 != 3 && i19 != 4) {
                                    if (i19 == 5) {
                                        wre wreVar = (wre) view3;
                                        if (r96Var.f) {
                                            wreVar.l(r96Var.c, rd7.g1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i20 = i + 1;
                                    boolean z8 = i20 < arrayList4.size() && ((r96) arrayList4.get(i20)).a != 2;
                                    w96 w96Var = (w96) view3;
                                    Switch r2 = w96Var.f;
                                    ImageView imageView3 = w96Var.e;
                                    xo xoVar = w96Var.d;
                                    ImageView imageView4 = w96Var.a;
                                    ac acVar = w96Var.c;
                                    int i21 = r96Var.a;
                                    String str3 = r96Var.c;
                                    int i22 = r96Var.e;
                                    cg2 cg2Var = w96Var.h;
                                    if (i21 == 3) {
                                        cg2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(r96Var.d);
                                        acVar.setText(str3);
                                        boolean z9 = Integer.bitCount(i22) > 1;
                                        w96Var.w = z9;
                                        if (z9) {
                                            w96Var.c(r96Var, false);
                                            xoVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            xoVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(a3i.e(i22), false);
                                        w96Var.r = Integer.bitCount(i22) > 1;
                                    } else {
                                        cg2Var.setVisibility(0);
                                        cg2Var.a(a3i.e(i22), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        xoVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str3);
                                        acVar.setTranslationX(pm.M(41.0f) * (md6.a0 ? -2.2f : 1.0f));
                                        w96Var.w = false;
                                        w96Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) w96Var.b.getLayoutParams();
                                    if (r96Var.a == 3) {
                                        f = (md6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = pm.M(f);
                                    w96Var.n = z8;
                                    w96Var.setWillNotDraw((z8 || w96Var.r) ? false : true);
                                    w96Var.b(a3i.f(), false);
                                    break;
                                }
                            } else {
                                mse mseVar4 = (mse) view3;
                                String str4 = r96Var.c;
                                if (TextUtils.isEmpty(str4)) {
                                    mseVar4.setFixedSize(12);
                                } else {
                                    mseVar4.setFixedSize(0);
                                }
                                mseVar4.setText(str4);
                                mseVar4.setContentDescription(str4);
                                mseVar4.setBackground(null);
                                break;
                            }
                        } else {
                            ((v96) view3).a();
                            break;
                        }
                    } else {
                        ((bh5) view3).setText(r96Var.c);
                        break;
                    }
                }
                break;
            case 6:
                int i23 = z89Var.f;
                if (i23 == 0 || i23 == 3) {
                    m59 m59Var = (m59) z89Var.a;
                    m59Var.setScaleX(1.0f);
                    m59Var.setScaleY(1.0f);
                    m59Var.d(i, ((f59) ((o59) this.e).d.get(i)).c);
                    break;
                }
            case 7:
                View view4 = z89Var.a;
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.e;
                ArrayList arrayList5 = saveToGallerySettingsActivity.s;
                if (((xs9) arrayList5.get(i)).a != 1) {
                    if (((xs9) arrayList5.get(i)).a != 6) {
                        if (((xs9) arrayList5.get(i)).a != 7) {
                            if (((xs9) arrayList5.get(i)).a != 5) {
                                if (((xs9) arrayList5.get(i)).a == 2) {
                                    vhf vhfVar2 = (vhf) view4;
                                    zs9 zs9Var = ((xs9) arrayList5.get(i)).c;
                                    Object f22 = saveToGallerySettingsActivity.getMessagesController().f2(zs9Var.d);
                                    if (f22 instanceof w8d) {
                                        w8d w8dVar2 = (w8d) f22;
                                        charSequence = w8dVar2.self ? md6.M0(2131745430, null) : wu2.m(0, w8dVar2.first_name, w8dVar2.last_name);
                                    } else {
                                        charSequence = f22 instanceof jlb ? ((jlb) f22).title : null;
                                    }
                                    vhfVar2.setSelfAsSavedMessages(true);
                                    StringBuilder sb = new StringBuilder();
                                    if (zs9Var.a()) {
                                        if (zs9Var.a) {
                                            sb.append(md6.M0(2131745449, null));
                                        }
                                        if (zs9Var.b) {
                                            if (sb.length() != 0) {
                                                sb.append(", ");
                                            }
                                            long j = zs9Var.c;
                                            if (j <= 0 || j >= 4194304000L) {
                                                sb.append(md6.a0("SaveToGalleryVideos", null, 2131745442, new Object[0]));
                                            } else {
                                                sb.append(md6.a0("SaveToGalleryVideosUpTo", null, 2131745441, pm.j0(j, true, false)));
                                            }
                                        }
                                    } else {
                                        sb.append(md6.M0(2131745450, null));
                                    }
                                    vhfVar2.e(f22, charSequence, sb, i == arrayList5.size() + (-1) || ((xs9) arrayList5.get(i + 1)).a == 2);
                                    break;
                                }
                            } else {
                                ((bh5) view4).setText(((xs9) arrayList5.get(i)).d);
                                break;
                            }
                        } else {
                            mse mseVar5 = (mse) view4;
                            if (i != saveToGallerySettingsActivity.h) {
                                mseVar5.setText(((xs9) arrayList5.get(i)).d);
                                break;
                            } else {
                                long j2 = saveToGallerySettingsActivity.i0().c;
                                if (saveToGallerySettingsActivity.c == null) {
                                    int i24 = saveToGallerySettingsActivity.a;
                                    if (i24 != 1) {
                                        if (i24 != 4) {
                                            if (i24 == 2) {
                                                mseVar5.setText(md6.a0("SaveToGalleryVideoHintGroup", null, 2131745444, new Object[0]));
                                                break;
                                            }
                                        } else {
                                            mseVar5.setText(md6.a0("SaveToGalleryVideoHintChannels", null, 2131745446, new Object[0]));
                                            break;
                                        }
                                    } else {
                                        mseVar5.setText(md6.a0("SaveToGalleryVideoHintUser", null, 2131745443, new Object[0]));
                                        break;
                                    }
                                } else {
                                    mseVar5.setText(md6.a0("SaveToGalleryVideoHintCurrent", null, 2131745445, new Object[0]));
                                    break;
                                }
                            }
                        }
                    } else {
                        ase aseVar2 = (ase) view4;
                        at9 i0 = saveToGallerySettingsActivity.i0();
                        if (i != saveToGallerySettingsActivity.e) {
                            aseVar2.f(md6.M0(2131745442, null), i0.b, false);
                            int i25 = eve.Rj;
                            aseVar2.c(saveToGallerySettingsActivity.getThemedColor(i25), R.drawable.msg_filled_data_videos);
                            saveToGallerySettingsActivity.h0(aseVar2, i25);
                            break;
                        } else {
                            aseVar2.f(md6.M0(2131745449, null), i0.a, true);
                            int i26 = eve.Uj;
                            aseVar2.c(saveToGallerySettingsActivity.getThemedColor(i26), R.drawable.msg_filled_data_photos);
                            saveToGallerySettingsActivity.h0(aseVar2, i26);
                            break;
                        }
                    }
                } else {
                    ((wre) view4).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
                    break;
                }
                break;
            case 8:
                n6f n6fVar = (n6f) this.e;
                ArrayList arrayList6 = n6fVar.b;
                long j3 = n6fVar.a;
                int i27 = z89Var.f;
                View view5 = z89Var.a;
                if (i27 != 0) {
                    if (i27 == 3) {
                        l6f l6fVar = (l6f) view5;
                        l6fVar.setCurrentDialogId(-j3);
                        l6fVar.e5 = i != arrayList6.size() - 1 || n6fVar.R.Z0();
                        l6fVar.f5 = i;
                        break;
                    }
                } else {
                    xvb xvbVar = ((i6f) n6fVar.b.get(i)).c;
                    int i28 = i + 1;
                    xvb xvbVar2 = i28 < n6fVar.b.size() ? ((i6f) n6fVar.b.get(i28)).c : null;
                    l6f l6fVar2 = (l6f) view5;
                    a9c a9cVar = xvbVar.topMessage;
                    xvb xvbVar3 = l6fVar2.Q;
                    int i29 = xvbVar3 == null ? 0 : xvbVar3.id;
                    int i30 = xvbVar.id;
                    boolean z10 = i29 == i30 && l6fVar2.f5 == i && n6fVar.K;
                    if (a9cVar != null) {
                        i5 = ((e) n6fVar).currentAccount;
                        n57 n57Var = new n57(i5, a9cVar, false, false);
                        if (!n6fVar.getMessagesController().F2(-j3)) {
                            boolean z11 = z10;
                            i4 = i30;
                            l6fVar2.c0(xvbVar, -j3, n57Var, n6fVar.isInPreviewMode(), z11);
                            l6fVar2 = l6fVar2;
                            z3 = z11;
                            l6fVar2.e5 = i != arrayList6.size() - 1 || n6fVar.R.Z0();
                            boolean z12 = xvbVar.pinned;
                            l6fVar2.x2 = z12 && (xvbVar2 == null || !xvbVar2.pinned);
                            l6fVar2.setPinForced(z12 && !xvbVar.hidden);
                            l6fVar2.f5 = i;
                            if (!n6fVar.getMessagesController().F2(-j3)) {
                                l6fVar2.setTopicIcon(xvbVar);
                            }
                            l6fVar2.Y(n6fVar.e0.contains(Integer.valueOf(i4)), z3);
                            l6fVar2.setDialogSelected(n6fVar.U0 != ((long) i4));
                            l6fVar2.W(n6fVar.f0, true);
                            break;
                        } else {
                            l6fVar2.t0 = true;
                            l6fVar2.x = true;
                            l6fVar2.Q = xvbVar;
                            l6fVar2.L = (byte) 72;
                            l6fVar2.a0 = 42.0f;
                            l6fVar2.M = (byte) 72;
                            l6fVar2.N = (byte) 78;
                            l6fVar2.Z(pth.n(xvbVar.from_id), n57Var, a9cVar.date, false, false);
                            l6fVar2.v0 = true;
                            l6fVar2.w2 = i28 < b();
                        }
                    }
                    z3 = z10;
                    i4 = i30;
                    if (!n6fVar.getMessagesController().F2(-j3)) {
                    }
                    l6fVar2.Y(n6fVar.e0.contains(Integer.valueOf(i4)), z3);
                    l6fVar2.setDialogSelected(n6fVar.U0 != ((long) i4));
                    l6fVar2.W(n6fVar.f0, true);
                }
                break;
            default:
                q6f q6fVar = (q6f) this.e;
                ArrayList arrayList7 = q6fVar.d;
                if (((p6f) arrayList7.get(i)).a == 2) {
                    b5f b5fVar = (b5f) z89Var.a;
                    long j4 = q6fVar.c;
                    xvb xvbVar4 = ((p6f) arrayList7.get(i)).c;
                    vf0 vf0Var = b5fVar.b;
                    dp4.p(vf0Var, xvbVar4, false, false, null);
                    if (vf0Var != null && vf0Var.getImageReceiver() != null && (vf0Var.getImageReceiver().s() instanceof cp4)) {
                        ((cp4) vf0Var.getImageReceiver().s()).a(eve.v0(null, eve.W8, false));
                    }
                    b5fVar.c.setText(xvbVar4.title);
                    TextView textView = b5fVar.d;
                    rd7 w1 = rd7.w1(yhf.w0);
                    long j5 = xvbVar4.id;
                    if (w1.getMessagesController().t2(j4, j5, null)) {
                        int i31 = w1.c4.getInt("notifyuntil_" + is7.r(j4, j5, false), 0);
                        M0 = i31 >= w1.getConnectionsManager().getCurrentTime() ? md6.a0("NotificationsMutedForHint", null, 2131747432, md6.c0(i31)) : md6.M0(2131747433, null);
                    } else {
                        M0 = md6.M0(2131747388, null);
                    }
                    textView.setText(M0);
                    b5fVar.a = i == arrayList7.size() - 1 || ((p6f) arrayList7.get(i + 1)).a == 2;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v118, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, b5f] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, h83] */
    /* JADX WARN: Type inference failed for: r11v0, types: [ave] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        ave aveVar;
        ave aveVar2;
        KeyEvent.Callback callback;
        View mseVar;
        View view3;
        int i2;
        TLObject O0;
        int i3;
        View view4;
        boolean z;
        int i4;
        View view5;
        byte b = this.d;
        Object obj = this.e;
        byte b2 = 2;
        final byte b3 = 0;
        final byte b4 = 1;
        ?? r11 = 0;
        View view6 = null;
        View view7 = null;
        View w96Var = null;
        switch (b) {
            case 0:
                f83 f83Var = (f83) obj;
                ave aveVar3 = f83Var.r2;
                if (i == 0) {
                    Context context = f83Var.getContext();
                    int[] iArr = i83.s;
                    c83 c83Var = new c83(this, context, iArr.length, iArr, i83.w);
                    f83Var.y3 = c83Var;
                    c83Var.setInterceptTouch(false);
                    View view8 = f83Var.y3;
                    view8.setTag(-33024);
                    view = view8;
                } else if (i == 1) {
                    Context context2 = f83Var.getContext();
                    ?? h83Var = new h83(context2);
                    TextView textView = new TextView(context2);
                    h83Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    fwe.X(textView, eve.s6, null);
                    h83Var.addView(textView, f2i.d(-1, -2.0f, jq7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    h83Var.setTag(-33024);
                    view = h83Var;
                } else if (i == 3) {
                    view = new mse(f83Var.getContext());
                } else if (i == 4) {
                    View bh5Var = new bh5(f83Var.getContext());
                    fwe.h(eve.X5, aveVar3, bh5Var);
                    view = bh5Var;
                } else if (i != 5) {
                    byte b5 = 6;
                    if (i == 6) {
                        g83 g83Var = new g83(f83Var.getContext());
                        g83Var.a = new Path();
                        Paint paint = new Paint(1);
                        g83Var.b = paint;
                        g83Var.c = true;
                        paint.setShadowLayer(pm.M(1.0f), 0.0f, pm.M(-0.66f), 251658240);
                        paint.setColor(eve.v0(null, eve.X5, false));
                        view = g83Var;
                    } else if (i != 7) {
                        view = new y73(f83Var.z3, f83Var.getContext());
                    } else {
                        View m62Var = new m62(f83Var.getContext(), b5);
                        int i5 = eve.X5;
                        int i6 = f83.A3;
                        fwe.h(i5, f83Var.r2, m62Var);
                        view = m62Var;
                    }
                } else {
                    wre wreVar = new wre(f83Var.getContext());
                    fwe.W(wreVar.getTextView(), eve.j7, aveVar3);
                    fwe.h(eve.X5, aveVar3, wreVar);
                    view = wreVar;
                }
                return new k79(view);
            case 1:
                pt ptVar = (pt) obj;
                return new k79(i == 0 ? new bh5(ptVar.getParentActivity()) : i == 1 ? new ase(ptVar.getParentActivity()) : new mse(ptVar.getParentActivity()));
            case 2:
                wp0 wp0Var = (wp0) obj;
                switch (i) {
                    case 0:
                        view2 = new oza(wp0Var.getParentActivity(), 2);
                        break;
                    case 1:
                    case 16:
                        gl1 gl1Var = new gl1(wp0Var.getParentActivity(), null);
                        gl1Var.setPadding(gl1Var.getPaddingLeft(), pm.M(16.0f), gl1Var.getRight(), pm.M(16.0f));
                        view2 = gl1Var;
                        break;
                    case 2:
                        view2 = new uba(viewGroup.getContext(), 0, 0);
                        break;
                    case 3:
                        s66 s66Var = new s66(wp0Var.getParentActivity(), wp0Var, null, false, false);
                        s66Var.d.setVisibility(8);
                        s66Var.a.setGravity(17);
                        s66Var.h.setVisibility(8);
                        s66Var.w.setVisibility(8);
                        s66Var.setPadding(pm.M(11.0f), 0, pm.M(11.0f), pm.M(24.0f));
                        view2 = s66Var;
                        break;
                    case 4:
                    default:
                        tag.b();
                        return null;
                    case 5:
                        view2 = new i05(wp0Var.getParentActivity());
                        break;
                    case 6:
                        Context context3 = viewGroup.getContext();
                        aveVar = ((e) wp0Var).resourceProvider;
                        view2 = new mse(20, aveVar, context3);
                        break;
                    case 7:
                        view2 = new nk4(wp0Var.getParentActivity(), 8, (byte) 0);
                        break;
                    case 8:
                        c6 c6Var = new c6(wp0Var.getParentActivity(), b2);
                        TextView textView2 = new TextView(wp0Var.getParentActivity());
                        vd4.v(14.0f, lc2.V(wp0Var.m0) ? 2131747770 : 2131747771, 1, textView2, null);
                        fwe.X(textView2, eve.s6, null);
                        textView2.setGravity(17);
                        c6Var.addView(textView2, f2i.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                        view2 = c6Var;
                        break;
                    case 9:
                        rp0 rp0Var = new rp0(wp0Var.getParentActivity(), r11, b3);
                        rp0Var.a(eve.p6, eve.o6);
                        view2 = rp0Var;
                        break;
                    case 10:
                        wre wreVar2 = new wre(wp0Var.getParentActivity());
                        wreVar2.o(R.drawable.msg_gift_premium, md6.a0(null, null, 2131753467, new Object[0]), false);
                        wreVar2.s = 64;
                        int i7 = eve.k6;
                        wreVar2.g(i7, i7);
                        view2 = wreVar2;
                        break;
                    case 11:
                        view2 = new k05(wp0Var.getParentActivity());
                        break;
                    case 12:
                        gl1 gl1Var2 = new gl1(wp0Var.getParentActivity(), null);
                        gl1Var2.setPadding(gl1Var2.getPaddingLeft(), pm.M(16.0f), gl1Var2.getRight(), pm.M(8.0f));
                        view2 = gl1Var2;
                        break;
                    case 13:
                        Activity parentActivity = wp0Var.getParentActivity();
                        aveVar2 = ((e) wp0Var).resourceProvider;
                        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, aveVar2);
                        wp0Var.Z = scrollSlidingTextTabStrip;
                        int i8 = eve.oi;
                        int i9 = eve.ni;
                        scrollSlidingTextTabStrip.P = i8;
                        scrollSlidingTextTabStrip.Q = i9;
                        scrollSlidingTextTabStrip.updateColors();
                        wp0Var.Z.setCompactPills(true);
                        ey9 ey9Var = new ey9(this, wp0Var.getParentActivity());
                        wp0Var.Z.setDelegate(new mm9((Object) this, (byte) 12));
                        ey9Var.addView(wp0Var.Z, f2i.c(48.0f, -2));
                        view2 = ey9Var;
                        break;
                    case 14:
                        view2 = wp0Var.w0(wp0Var.getParentActivity());
                        break;
                    case 15:
                        wb wbVar = new wb(b2, wp0Var.getParentActivity(), this);
                        wbVar.setTag(-33024);
                        view2 = wbVar;
                        break;
                }
                return tm6.k(view2, view2, -1, -2);
            case 3:
                if (i != 1) {
                    if (i == 2) {
                        vhf vhfVar = new vhf(4, 0, null, viewGroup.getContext(), false, false);
                        fwe.h(eve.X5, null, vhfVar);
                        r11 = vhfVar;
                    } else if (i == 3) {
                        callback = new uba(viewGroup.getContext(), (s98) null);
                    } else if (i == 4) {
                        wre wreVar3 = new wre(viewGroup.getContext());
                        wreVar3.k(md6.M0(2131747447, null), false);
                        wreVar3.g(-1, eve.j7);
                        fwe.h(eve.X5, null, wreVar3);
                        callback = wreVar3;
                    }
                    return tm6.k(r11, r11, -1, -2);
                }
                wre wreVar4 = new wre(viewGroup.getContext());
                wreVar4.o(R.drawable.msg_contact_add, md6.M0(2131747455, null), true);
                wreVar4.g(eve.p6, eve.o6);
                fwe.h(eve.X5, null, wreVar4);
                callback = wreVar4;
                r11 = callback;
                return tm6.k(r11, r11, -1, -2);
            case 4:
                wf4 wf4Var = (wf4) obj;
                if (i == 8) {
                    mseVar = new tf4(wf4Var.getContext());
                    fwe.h(eve.b5, null, mseVar);
                } else if (i == 7) {
                    mseVar = new vf4(this, wf4Var.getContext(), wf4Var.a, wf4Var.S1.a);
                    fwe.h(eve.b5, null, mseVar);
                } else if (i == 6 || i == 3) {
                    mseVar = new mse(wf4Var.getContext());
                    fwe.h(eve.U6, null, mseVar);
                } else {
                    mseVar = new ke(wf4Var, wf4Var.getContext());
                }
                return new k79(mseVar);
            case 5:
                x96 x96Var = (x96) obj;
                Context context4 = viewGroup.getContext();
                if (i == 0) {
                    w96Var = new bh5(context4);
                } else if (i == 1) {
                    w96Var = new v96(x96Var, context4);
                } else if (i == 2) {
                    w96Var = new q96(context4);
                } else if (i == 3 || i == 4) {
                    w96Var = new w96(x96Var, context4);
                } else if (i == 5) {
                    w96Var = new wre(23, null, context4, false, true);
                }
                return new k79(w96Var);
            case 6:
                o59 o59Var = (o59) obj;
                if (i == 1) {
                    o59Var.V = new FrameLayout(o59Var.getContext());
                    ln8 ln8Var = new ln8(0, null, o59Var.getContext());
                    o59Var.y0 = ln8Var;
                    int v0 = eve.v0(null, eve.z8, false);
                    int i10 = eve.b5;
                    ln8Var.setColor(im2.f(0.7f, v0, eve.v0(null, i10, false)));
                    fwe.s(o59Var.y0, i10, null, PorterDuff.Mode.MULTIPLY);
                    o59Var.y0.setScaleX(0.0f);
                    o59Var.y0.setScaleY(0.0f);
                    o59Var.y0.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
                    o59Var.V.addView(o59Var.y0, f2i.e(26, 26, 17));
                    o59Var.y0.setOnClickListener(new View.OnClickListener(this) { // from class: e59
                        public final /* synthetic */ d83 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view9) {
                            byte b6 = b3;
                            d83 d83Var = this.b;
                            switch (b6) {
                                case 0:
                                    view9.getLocationOnScreen(new int[2]);
                                    o59 o59Var2 = (o59) d83Var.e;
                                    view9.getMeasuredWidth();
                                    view9.getMeasuredHeight();
                                    new gn8(o59Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((o59) d83Var.e).o();
                                    break;
                            }
                        }
                    });
                    view3 = o59Var.V;
                } else if (i != 2) {
                    view3 = new m59(o59Var, o59Var.getContext());
                } else {
                    o59Var.W = new ey9(o59Var, o59Var.getContext());
                    m43 m43Var = new m43(o59Var, o59Var.getContext());
                    o59Var.z0 = m43Var;
                    m43Var.setImageResource(R.drawable.msg_reactions_expand);
                    o59Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b6 = o59Var.Q0;
                    if (b6 == 1 || b6 == 2 || b6 == 4) {
                        o59Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        fwe.s(o59Var.z0, eve.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    m43 m43Var2 = o59Var.z0;
                    int M = pm.M(28.0f);
                    int i11 = eve.c6;
                    fwe.R(m43Var2, eve.g0(M, 0, im2.p(eve.v0(null, i11, false), 40)), null, fwe.g(i11, 40), null);
                    o59Var.z0.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
                    o59Var.z0.setContentDescription(md6.M0(2131754879, null));
                    o59Var.W.addView(o59Var.z0, f2i.e(30, 30, 17));
                    o59Var.z0.setOnClickListener(new View.OnClickListener(this) { // from class: e59
                        public final /* synthetic */ d83 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view9) {
                            byte b62 = b4;
                            d83 d83Var = this.b;
                            switch (b62) {
                                case 0:
                                    view9.getLocationOnScreen(new int[2]);
                                    o59 o59Var2 = (o59) d83Var.e;
                                    view9.getMeasuredWidth();
                                    view9.getMeasuredHeight();
                                    new gn8(o59Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((o59) d83Var.e).o();
                                    break;
                            }
                        }
                    });
                    view3 = o59Var.W;
                }
                int topOffset = ((o59Var.getLayoutParams().height - ((int) o59Var.getTopOffset())) - o59Var.getPaddingTop()) - o59Var.getPaddingBottom();
                view3.setLayoutParams(new l89(topOffset - pm.M(12.0f), topOffset));
                return new k79(view3);
            case 7:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                switch (i) {
                    case 1:
                        wre wreVar5 = new wre(viewGroup.getContext());
                        wreVar5.o(R.drawable.msg_contact_add, md6.M0(2131747455, null), true);
                        wreVar5.g(eve.p6, eve.o6);
                        fwe.h(eve.X5, null, wreVar5);
                        view4 = wreVar5;
                        view7 = view4;
                        break;
                    case 2:
                        vhf vhfVar2 = new vhf(4, 0, null, viewGroup.getContext(), false, false);
                        fwe.h(eve.X5, null, vhfVar2);
                        view7 = vhfVar2;
                        break;
                    case 3:
                        view4 = new uba(viewGroup.getContext(), (s98) null);
                        view7 = view4;
                        break;
                    case 4:
                        wre wreVar6 = new wre(viewGroup.getContext());
                        wreVar6.k(md6.M0(2131747447, null), false);
                        wreVar6.g(-1, eve.j7);
                        fwe.h(eve.X5, null, wreVar6);
                        view4 = wreVar6;
                        view7 = view4;
                        break;
                    case 5:
                        View bh5Var2 = new bh5(viewGroup.getContext());
                        fwe.h(eve.X5, null, bh5Var2);
                        view4 = bh5Var2;
                        view7 = view4;
                        break;
                    case 6:
                        View aseVar = new ase(viewGroup.getContext());
                        fwe.h(eve.X5, null, aseVar);
                        view4 = aseVar;
                        view7 = view4;
                        break;
                    case 7:
                        view7 = new mse(viewGroup.getContext());
                        break;
                    case 8:
                        ?? linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                        linearLayout.setOrientation(1);
                        ly9 ly9Var = new ly9(saveToGallerySettingsActivity.getParentActivity());
                        FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                        ys9 ys9Var = new ys9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        ys9Var.setTextSize(pm.M(13.0f));
                        ys9Var.setText(pm.j0(524288L, true, false));
                        frameLayout.addView(ys9Var, f2i.e(-2, -2, 83));
                        ys9 ys9Var2 = new ys9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        ys9Var2.setTextSize(pm.M(13.0f));
                        frameLayout.addView(ys9Var2, f2i.e(-2, -2, 81));
                        ys9 ys9Var3 = new ys9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        ys9Var3.setTextSize(pm.M(13.0f));
                        long j = 4194304000L;
                        ys9Var3.setText(pm.j0(4194304000L, true, false));
                        frameLayout.addView(ys9Var3, f2i.e(-2, -2, 85));
                        linearLayout.addView(frameLayout, f2i.t(-1, 20, 0, 21, 10, 21, 0));
                        linearLayout.addView(ly9Var, f2i.t(-1, 38, 0, 5, 0, 5, 4));
                        long j2 = saveToGallerySettingsActivity.i0().c;
                        if (j2 >= 0 && j2 <= 4194304000L) {
                            j = j2;
                        }
                        ly9Var.setReportChanges(true);
                        ly9Var.setDelegate(new ll2((byte) 17, this, ly9Var, ys9Var, ys9Var2, ys9Var3, false));
                        ly9Var.setProgress(((float) j) > 7.340032E7f ? b50.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                        ly9Var.y.n(false, ly9Var.getProgress());
                        fwe.h(eve.X5, null, linearLayout);
                        view7 = linearLayout;
                        break;
                    case 9:
                        uhf uhfVar = new uhf(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                        if (pth.D(saveToGallerySettingsActivity.b)) {
                            i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                            O0 = rd7.w1(i3).b2(Long.valueOf(saveToGallerySettingsActivity.b));
                        } else {
                            i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                            O0 = rd7.w1(i2).O0(Long.valueOf(-saveToGallerySettingsActivity.b));
                        }
                        uhfVar.a(null, O0);
                        fwe.h(eve.X5, saveToGallerySettingsActivity.getResourceProvider(), uhfVar);
                        view4 = uhfVar;
                        view7 = view4;
                        break;
                    case 10:
                        view4 = new uba(viewGroup.getContext(), (s98) null);
                        view7 = view4;
                        break;
                }
                return tm6.k(view7, view7, -1, -2);
            case 8:
                n6f n6fVar = (n6f) obj;
                if (i != 0 && i != 3) {
                    if (i == 2) {
                        c91 c91Var = new c91(this, n6fVar.getParentActivity());
                        n6fVar.I0 = c91Var;
                        return new k79(c91Var);
                    }
                    fl4 fl4Var = new fl4(viewGroup.getContext(), null);
                    fl4Var.setViewType(24);
                    fl4Var.setIsSingleCell(true);
                    fl4Var.x = true;
                    return new k79(fl4Var);
                }
                l6f l6fVar = new l6f(n6fVar, viewGroup.getContext(), false);
                if (i == 3) {
                    i4 = ((e) n6fVar).currentAccount;
                    boolean x = hif.x(rd7.w1(i4).b2(Long.valueOf(-n6fVar.a)));
                    l6fVar.setForumIcon(dp4.d(ap4.k[0], ""));
                    l6fVar.setTitleOverride(md6.M0(!x ? 2131753021 : 2131753023, null));
                    l6fVar.setCustomMessage(md6.M0(!x ? 2131753022 : 2131753024, null));
                }
                z = ((e) n6fVar).inPreviewMode;
                l6fVar.n0 = z;
                l6fVar.setArchivedPullAnimation(n6fVar.x);
                return new k79(l6fVar);
            default:
                if (i == 1) {
                    wre wreVar7 = new wre(viewGroup.getContext());
                    wreVar7.o(R.drawable.msg_contact_add, md6.M0(2131747455, null), true);
                    wreVar7.g(eve.p6, eve.o6);
                    fwe.h(eve.X5, null, wreVar7);
                    view5 = wreVar7;
                } else if (i == 2) {
                    Context context5 = viewGroup.getContext();
                    ?? b5fVar = new b5f(context5);
                    vf0 vf0Var = new vf0(context5);
                    b5fVar.b = vf0Var;
                    b5fVar.addView(vf0Var, f2i.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context5);
                    b5fVar.c = textView3;
                    vd4.x(textView3, eve.A6, null, 1, 16.0f);
                    textView3.setMaxLines(1);
                    b5fVar.addView(textView3, f2i.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                    TextView textView4 = new TextView(context5);
                    b5fVar.d = textView4;
                    fwe.X(textView4, eve.s6, null);
                    textView4.setTextSize(1, 14.0f);
                    b5fVar.addView(textView4, f2i.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                    fwe.h(eve.X5, null, b5fVar);
                    view5 = b5fVar;
                } else {
                    if (i != 3) {
                        if (i == 4) {
                            wre wreVar8 = new wre(viewGroup.getContext());
                            wreVar8.k(md6.M0(2131747447, null), false);
                            wreVar8.g(-1, eve.j7);
                            fwe.h(eve.X5, null, wreVar8);
                            view5 = wreVar8;
                        }
                        return tm6.k(view6, view6, -1, -2);
                    }
                    view5 = new uba(viewGroup.getContext(), (s98) null);
                }
                view6 = view5;
                return tm6.k(view6, view6, -1, -2);
        }
    }

    @Override // d89
    public final void y(z89 z89Var) {
        int b;
        switch (this.d) {
            case 6:
                ArrayList arrayList = ((o59) this.e).d;
                int i = z89Var.f;
                if ((i == 0 || i == 3) && (b = z89Var.b()) >= 0 && b < arrayList.size()) {
                    ((m59) z89Var.a).f(((f59) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
