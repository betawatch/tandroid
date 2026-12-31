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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i93 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ i93(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f93 f93Var = (f93) ((k93) obj).n3.get(rc9Var.b());
                int i = f93Var.a;
                if (i != 5) {
                    if (i != 2 || f93Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = rc9Var.f;
                if (i2 == 2 || i2 == 0) {
                    break;
                }
            case 2:
                break;
            case 3:
                int i3 = rc9Var.f;
                if (i3 != 1 && i3 != 2 && i3 != 4) {
                    break;
                }
                break;
            case 4:
                int i4 = rc9Var.f;
                if (i4 != 8 && i4 != 7) {
                    break;
                }
                break;
            case 5:
                int i5 = rc9Var.f;
                if (i5 != 4 && i5 != 3 && i5 != 5) {
                    break;
                }
                break;
            case 6:
                break;
            case 7:
                int i6 = rc9Var.f;
                if (i6 != 1 && i6 != 2 && i6 != 4 && i6 != 6) {
                    break;
                }
                break;
            case 8:
                int i7 = rc9Var.f;
                if (i7 != 0 && i7 != 3) {
                    break;
                }
                break;
            default:
                int i8 = rc9Var.f;
                if (i8 != 1 && i8 != 2 && i8 != 4) {
                    break;
                }
                break;
        }
        return false;
    }

    public final vb9 F() {
        return ((ph4) this.e).m1.getAdapter();
    }

    @Override // vb9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((k93) obj).n3.size();
            case 1:
                return ((pt) obj).h.size();
            case 2:
                return ((zp0) obj).g0.size();
            case 3:
                return ((k71) obj).c.size();
            case 4:
                return ((ph4) obj).Y1.size();
            case 5:
                return ((ac6) obj).s.size();
            case 6:
                return ((c99) obj).d.size();
            case 7:
                return ((SaveToGallerySettingsActivity) obj).s.size();
            case 8:
                return ((l6f) obj).b.size() + 1;
            default:
                return ((o6f) obj).d.size();
        }
    }

    @Override // vb9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((f93) ((k93) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((pt) obj).h;
                if (i < 0 || i >= arrayList.size()) {
                    return 0;
                }
                return ((ot) arrayList.get(i)).a;
            case 2:
                return ((yp0) ((zp0) obj).g0.get(i)).a;
            case 3:
                return ((j71) ((k71) obj).c.get(i)).a;
            case 4:
                return ((th4) ((ph4) obj).Y1.get(i)).a;
            case 5:
                ArrayList arrayList2 = ((ac6) obj).s;
                if (i < 0 || i >= arrayList2.size()) {
                    return 2;
                }
                return ((ub6) arrayList2.get(i)).a;
            case 6:
                return ((t89) ((c99) obj).d.get(i)).a;
            case 7:
                return ((fx9) ((SaveToGallerySettingsActivity) obj).s.get(i)).a;
            case 8:
                if (i != b() - 1) {
                    return ((g6f) ((l6f) obj).b.get(i)).a;
                }
                return 2;
            default:
                return ((n6f) ((o6f) obj).d.get(i)).a;
        }
    }

    @Override // vb9
    public final void f() {
        switch (this.d) {
            case 4:
                F().f();
                break;
            case 8:
                ((l6f) this.e).c = b();
                super.f();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // vb9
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

    @Override // vb9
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

    @Override // vb9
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

    @Override // vb9
    public final void n(int i, int i2, Object obj) {
        switch (this.d) {
            case 4:
                F().n(i + 1, i2, obj);
                break;
            default:
                super.n(i, i2, obj);
                break;
        }
    }

    @Override // vb9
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

    @Override // vb9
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
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        boolean z2;
        zp0 zp0Var;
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
                k93 k93Var = (k93) this.e;
                ArrayList arrayList = k93Var.n3;
                int b = rc9Var.b();
                View view = rc9Var.a;
                f93 f93Var = (f93) arrayList.get(b);
                int i6 = rc9Var.f;
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                if (i6 != 4) {
                                    if (i6 != 5) {
                                        if (i6 == 6) {
                                            ((l93) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((rre) view).k(f93Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((xi5) view).setText(f93Var.f);
                                    break;
                                }
                            } else {
                                ((hse) view).setText(f93Var.f);
                                break;
                            }
                        } else {
                            d93 d93Var = (d93) view;
                            int i7 = f93Var.d;
                            int i8 = f93Var.e;
                            int i9 = f93Var.c;
                            CharSequence charSequence2 = f93Var.f;
                            String str2 = f93Var.g;
                            int i10 = i + 1;
                            boolean z4 = i10 < b() && ((f93) arrayList.get(i10)).a == i6;
                            ImageView imageView = d93Var.a;
                            if (i9 == 0) {
                                imageView.setVisibility(8);
                                z = true;
                            } else {
                                imageView.setVisibility(0);
                                boolean o = ave.I.o();
                                z = true;
                                t87 t87Var = new t87((byte) 1);
                                t87Var.b(i7, i8);
                                t87Var.b = o;
                                imageView.setBackground(t87Var);
                                imageView.setImageResource(i9);
                            }
                            d93Var.b.setText(charSequence2);
                            d93Var.d.setText(str2);
                            d93Var.e = z4;
                            d93Var.setWillNotDraw(z4 ^ z);
                            int i11 = f93Var.h;
                            if (i11 >= 0) {
                                j93[] j93VarArr = k93Var.r3;
                                if (i11 >= j93VarArr.length || j93VarArr[i11].c > 0) {
                                    bool = Boolean.valueOf(k93Var.t3[i11]);
                                }
                            }
                            ImageView imageView2 = d93Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(t43.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((m93) view).a.setText(f93Var.f);
                        break;
                    }
                } else {
                    h71 h71Var = (h71) view;
                    if (k93Var.r3 != null) {
                        h71Var.e(k93Var.u3, k93Var.i3, k93Var.s3);
                    }
                    k93Var.i3 = false;
                    break;
                }
                break;
            case 1:
                if (i >= 0 && i < ((pt) this.e).h.size()) {
                    ot otVar = (ot) ((pt) this.e).h.get(i);
                    int i12 = i + 1;
                    boolean z5 = i12 < ((pt) this.e).h.size() && ((ot) ((pt) this.e).h.get(i12)).a == otVar.a;
                    int i13 = rc9Var.f;
                    if (i13 != 0) {
                        if (i13 != 2) {
                            if (i13 == 1) {
                                vre vreVar = (vre) rc9Var.a;
                                byte b2 = otVar.d;
                                if (b2 == 1) {
                                    z2 = ((pt) this.e).d.keep_archived_unmuted;
                                    vreVar.setCheckBoxIcon(0);
                                } else if (b2 == 4) {
                                    z2 = ((pt) this.e).d.keep_archived_folders;
                                    vreVar.setCheckBoxIcon(0);
                                } else if (b2 == 7) {
                                    pt ptVar = (pt) this.e;
                                    boolean z6 = ptVar.d.archive_and_mute_new_noncontact_peers;
                                    vreVar.setCheckBoxIcon((ptVar.getUserConfig().p() || ((pt) this.e).getMessagesController().r4.d1.f) ? 0 : R.drawable.permission_locked);
                                    z2 = z6;
                                }
                                vreVar.f(otVar.c, z2, z5);
                                break;
                            }
                        } else {
                            hse hseVar = (hse) rc9Var.a;
                            if (!TextUtils.isEmpty(otVar.c)) {
                                hseVar.setFixedSize(0);
                                hseVar.setText(otVar.c);
                                break;
                            } else {
                                hseVar.setFixedSize(12);
                                hseVar.setText(null);
                                break;
                            }
                        }
                    } else {
                        ((xi5) rc9Var.a).setText(otVar.c);
                        break;
                    }
                }
                break;
            case 2:
                int i14 = rc9Var.f;
                if (i14 != 4 && i14 != 14 && i14 != 15) {
                    if (i14 != 1 && i14 != 12 && i14 != 16) {
                        if (i14 != 0) {
                            if (i14 != 5) {
                                if (i14 != 6) {
                                    if (i14 != 9) {
                                        if (i14 != 3) {
                                            if (i14 != 11) {
                                                if (i14 == 13) {
                                                    if (((zp0) this.e).Z.getTag() == null || ((Integer) ((zp0) this.e).Z.getTag()).intValue() != Objects.hash(Integer.valueOf(((zp0) this.e).s0), Integer.valueOf(((zp0) this.e).r0))) {
                                                        zp0 zp0Var2 = (zp0) this.e;
                                                        zp0Var2.Z.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(zp0Var2.s0), Integer.valueOf(((zp0) this.e).r0))));
                                                        ((zp0) this.e).Z.g();
                                                        zp0 zp0Var3 = (zp0) this.e;
                                                        zp0Var3.Z.a(0, rf6.G(zp0Var3.s0, "BoostingBoostsCount", new Object[0]), null);
                                                        if (gg7.w1(((zp0) this.e).W).r4.g2.f && (i2 = (zp0Var = (zp0) this.e).r0) > 0 && i2 != zp0Var.s0) {
                                                            zp0Var.Z.a(1, rf6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                                                        }
                                                        zp0 zp0Var4 = (zp0) this.e;
                                                        zp0Var4.Z.setInitialTabId(zp0Var4.h0);
                                                        ((zp0) this.e).Z.c();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                upc upcVar = ((yp0) ((zp0) this.e).g0.get(i)).e;
                                                g25 g25Var = (g25) rc9Var.a;
                                                if (upcVar instanceof vpc) {
                                                    g25Var.e(upcVar, rf6.G(upcVar.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), rf6.G(upcVar.quantity, "BoostingSubscriptionsCountPlural", rf6.G(((vpc) upcVar).months, "PrepaidGiveawayMonths", new Object[0])), !r0.f);
                                                } else if (upcVar instanceof wpc) {
                                                    wpc wpcVar = (wpc) upcVar;
                                                    g25Var.e(upcVar, rf6.H(',', "BoostingStarsCountPlural", (int) wpcVar.stars), rf6.G(wpcVar.quantity, "AmongWinners", new Object[0]), !r0.f);
                                                }
                                                g25Var.setImage(upcVar);
                                                g25Var.setAvatarPadding(5);
                                                break;
                                            }
                                        } else {
                                            ((w86) rc9Var.a).setLink(((yp0) ((zp0) this.e).g0.get(i)).c);
                                            break;
                                        }
                                    } else {
                                        kn6 kn6Var = (kn6) rc9Var.a;
                                        zp0 zp0Var5 = (zp0) this.e;
                                        if (zp0Var5.h0 != 0) {
                                            kn6Var.b(R.drawable.arrow_more, 5, rf6.G(zp0Var5.f0, "BoostingShowMoreGifts", new Object[0]), false);
                                            break;
                                        } else {
                                            kn6Var.b(R.drawable.arrow_more, 5, rf6.G(zp0Var5.d0, "BoostingShowMoreBoosts", new Object[0]), false);
                                            break;
                                        }
                                    }
                                } else {
                                    hse hseVar2 = (hse) rc9Var.a;
                                    hseVar2.setText(((yp0) ((zp0) this.e).g0.get(i)).c);
                                    hseVar2.setTextColor(ave.q1(0.875f, -1));
                                    break;
                                }
                            } else {
                                glb glbVar = ((yp0) ((zp0) this.e).g0.get(i)).d;
                                s8d b22 = gg7.w1(((zp0) this.e).W).b2(Long.valueOf(glbVar.user_id));
                                e25 e25Var = (e25) rc9Var.a;
                                int i15 = glbVar.multiplier;
                                int i16 = glbVar.expires;
                                e25Var.e(b22, uv2.n(b22), i15 > 1 ? rf6.a0("BoostsExpireOn", null, 2131753116, rf6.r(i16, false)) : rf6.a0("BoostExpireOn", null, 2131753616, rf6.r(i16, false)), !((yp0) ((zp0) this.e).g0.get(i)).f);
                                e25Var.setStatus(glbVar);
                                e25Var.setAvatarPadding(5);
                                break;
                            }
                        } else {
                            o4b o4bVar = (o4b) rc9Var.a;
                            o4bVar.a(Integer.toString(((zp0) this.e).X.level), 0, null, rf6.M0(2131753114, null));
                            zp0 zp0Var6 = (zp0) this.e;
                            nzc nzcVar = zp0Var6.X.premium_audience;
                            if (nzcVar != null) {
                                double d = nzcVar.total;
                                if (d != 0.0d) {
                                    o4bVar.a("≈" + ((int) ((zp0) this.e).X.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) nzcVar.part) / ((float) d)) * 100.0f)).concat("%"), rf6.M0(gd2.V(((zp0) this.e).m0) ? 2131746462 : 2131746572, null));
                                    o4bVar.a(String.valueOf(((zp0) this.e).X.boosts), 2, null, rf6.M0(2131753117, null));
                                    osd osdVar = ((zp0) this.e).X;
                                    o4bVar.a(String.valueOf(Math.max(0, osdVar.next_level_boosts - osdVar.boosts)), 3, null, rf6.M0(2131753112, null));
                                    o4bVar.setPadding(pm.M(23.0f), o4bVar.getPaddingTop(), pm.M(23.0f), o4bVar.getPaddingBottom());
                                    break;
                                }
                            }
                            o4bVar.a("~0", 1, "0%", rf6.M0(gd2.V(zp0Var6.m0) ? 2131746462 : 2131746572, null));
                            o4bVar.a(String.valueOf(((zp0) this.e).X.boosts), 2, null, rf6.M0(2131753117, null));
                            osd osdVar2 = ((zp0) this.e).X;
                            o4bVar.a(String.valueOf(Math.max(0, osdVar2.next_level_boosts - osdVar2.boosts)), 3, null, rf6.M0(2131753112, null));
                            o4bVar.setPadding(pm.M(23.0f), o4bVar.getPaddingTop(), pm.M(23.0f), o4bVar.getPaddingBottom());
                        }
                    } else {
                        nl1 nl1Var = (nl1) rc9Var.a;
                        nl1Var.setTitle(((yp0) ((zp0) this.e).g0.get(i)).c);
                        nl1Var.c(false);
                        if (rc9Var.f == 12) {
                            nl1Var.setPadding(pm.M(3.0f), nl1Var.getPaddingTop(), nl1Var.getPaddingRight(), nl1Var.getPaddingBottom());
                            break;
                        }
                    }
                }
                break;
            case 3:
                k71 k71Var = (k71) this.e;
                ArrayList arrayList2 = k71Var.c;
                if (((j71) arrayList2.get(i)).a == 2) {
                    whf whfVar = (whf) rc9Var.a;
                    c71 c71Var = ((j71) arrayList2.get(i)).c;
                    TLObject f2 = k71Var.getMessagesController().f2(c71Var.a);
                    if (f2 instanceof s8d) {
                        s8d s8dVar = (s8d) f2;
                        str = s8dVar.self ? rf6.M0(2131745430, null) : uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                    } else if (f2 instanceof iqb) {
                        str = ((iqb) f2).title;
                    }
                    whfVar.setSelfAsSavedMessages(true);
                    whfVar.e(f2, str, e71.f(c71Var.b), i == arrayList2.size() - 1 || ((j71) arrayList2.get(i + 1)).a == 2);
                    break;
                }
                break;
            case 4:
                int i17 = rc9Var.f;
                View view2 = rc9Var.a;
                ArrayList arrayList3 = ((ph4) this.e).Y1;
                th4 th4Var = (th4) arrayList3.get(i);
                int i18 = i + 1;
                boolean z7 = (i18 >= arrayList3.size() || (i3 = ((th4) arrayList3.get(i18)).a) == 3 || i3 == 6) ? false : true;
                if (i17 != 7) {
                    if (i17 != 6 && i17 != 3) {
                        if (i17 != 0 && i17 == 8) {
                            mh4 mh4Var = (mh4) view2;
                            mh4Var.a.setText(rf6.M0(2131751637, null));
                            if (mh4Var.c != z7) {
                                mh4Var.c = z7;
                                mh4Var.setWillNotDraw(!z7);
                                break;
                            }
                        }
                    } else {
                        hse hseVar3 = (hse) view2;
                        if (i17 != 6) {
                            hseVar3.setFixedSize(12);
                            hseVar3.setText("");
                            break;
                        } else {
                            hseVar3.setFixedSize(0);
                            hseVar3.setText(th4Var.d);
                            break;
                        }
                    }
                } else {
                    ((oh4) view2).c(th4Var.m, z7);
                    break;
                }
                break;
            case 5:
                ArrayList arrayList4 = ((ac6) this.e).s;
                if (i >= 0 && i < arrayList4.size()) {
                    ub6 ub6Var = (ub6) arrayList4.get(i);
                    int i19 = rc9Var.f;
                    View view3 = rc9Var.a;
                    if (i19 != 0) {
                        if (i19 != 1) {
                            if (i19 != 2) {
                                if (i19 != 3 && i19 != 4) {
                                    if (i19 == 5) {
                                        rre rreVar = (rre) view3;
                                        if (ub6Var.f) {
                                            rreVar.l(ub6Var.c, gg7.g1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i20 = i + 1;
                                    boolean z8 = i20 < arrayList4.size() && ((ub6) arrayList4.get(i20)).a != 2;
                                    zb6 zb6Var = (zb6) view3;
                                    Switch r2 = zb6Var.f;
                                    ImageView imageView3 = zb6Var.e;
                                    xo xoVar = zb6Var.d;
                                    ImageView imageView4 = zb6Var.a;
                                    ac acVar = zb6Var.c;
                                    int i21 = ub6Var.a;
                                    String str3 = ub6Var.c;
                                    int i22 = ub6Var.e;
                                    xg2 xg2Var = zb6Var.h;
                                    if (i21 == 3) {
                                        xg2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(ub6Var.d);
                                        acVar.setText(str3);
                                        boolean z9 = Integer.bitCount(i22) > 1;
                                        zb6Var.w = z9;
                                        if (z9) {
                                            zb6Var.c(ub6Var, false);
                                            xoVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            xoVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(a3i.e(i22), false);
                                        zb6Var.r = Integer.bitCount(i22) > 1;
                                    } else {
                                        xg2Var.setVisibility(0);
                                        xg2Var.a(a3i.e(i22), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        xoVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str3);
                                        acVar.setTranslationX(pm.M(41.0f) * (rf6.a0 ? -2.2f : 1.0f));
                                        zb6Var.w = false;
                                        zb6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zb6Var.b.getLayoutParams();
                                    if (ub6Var.a == 3) {
                                        f = (rf6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = pm.M(f);
                                    zb6Var.n = z8;
                                    zb6Var.setWillNotDraw((z8 || zb6Var.r) ? false : true);
                                    zb6Var.b(a3i.f(), false);
                                    break;
                                }
                            } else {
                                hse hseVar4 = (hse) view3;
                                String str4 = ub6Var.c;
                                if (TextUtils.isEmpty(str4)) {
                                    hseVar4.setFixedSize(12);
                                } else {
                                    hseVar4.setFixedSize(0);
                                }
                                hseVar4.setText(str4);
                                hseVar4.setContentDescription(str4);
                                hseVar4.setBackground(null);
                                break;
                            }
                        } else {
                            ((yb6) view3).a();
                            break;
                        }
                    } else {
                        ((xi5) view3).setText(ub6Var.c);
                        break;
                    }
                }
                break;
            case 6:
                int i23 = rc9Var.f;
                if (i23 == 0 || i23 == 3) {
                    a99 a99Var = (a99) rc9Var.a;
                    a99Var.setScaleX(1.0f);
                    a99Var.setScaleY(1.0f);
                    a99Var.d(i, ((t89) ((c99) this.e).d.get(i)).c);
                    break;
                }
            case 7:
                View view4 = rc9Var.a;
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.e;
                ArrayList arrayList5 = saveToGallerySettingsActivity.s;
                if (((fx9) arrayList5.get(i)).a != 1) {
                    if (((fx9) arrayList5.get(i)).a != 6) {
                        if (((fx9) arrayList5.get(i)).a != 7) {
                            if (((fx9) arrayList5.get(i)).a != 5) {
                                if (((fx9) arrayList5.get(i)).a == 2) {
                                    whf whfVar2 = (whf) view4;
                                    hx9 hx9Var = ((fx9) arrayList5.get(i)).c;
                                    Object f22 = saveToGallerySettingsActivity.getMessagesController().f2(hx9Var.d);
                                    if (f22 instanceof s8d) {
                                        s8d s8dVar2 = (s8d) f22;
                                        charSequence = s8dVar2.self ? rf6.M0(2131745430, null) : uv2.m(0, s8dVar2.first_name, s8dVar2.last_name);
                                    } else {
                                        charSequence = f22 instanceof iqb ? ((iqb) f22).title : null;
                                    }
                                    whfVar2.setSelfAsSavedMessages(true);
                                    StringBuilder sb = new StringBuilder();
                                    if (hx9Var.a()) {
                                        if (hx9Var.a) {
                                            sb.append(rf6.M0(2131745449, null));
                                        }
                                        if (hx9Var.b) {
                                            if (sb.length() != 0) {
                                                sb.append(", ");
                                            }
                                            long j = hx9Var.c;
                                            if (j <= 0 || j >= 4194304000L) {
                                                sb.append(rf6.a0("SaveToGalleryVideos", null, 2131745442, new Object[0]));
                                            } else {
                                                sb.append(rf6.a0("SaveToGalleryVideosUpTo", null, 2131745441, pm.j0(j, true, false)));
                                            }
                                        }
                                    } else {
                                        sb.append(rf6.M0(2131745450, null));
                                    }
                                    whfVar2.e(f22, charSequence, sb, i == arrayList5.size() + (-1) || ((fx9) arrayList5.get(i + 1)).a == 2);
                                    break;
                                }
                            } else {
                                ((xi5) view4).setText(((fx9) arrayList5.get(i)).d);
                                break;
                            }
                        } else {
                            hse hseVar5 = (hse) view4;
                            if (i != saveToGallerySettingsActivity.h) {
                                hseVar5.setText(((fx9) arrayList5.get(i)).d);
                                break;
                            } else {
                                long j2 = saveToGallerySettingsActivity.j0().c;
                                if (saveToGallerySettingsActivity.c == null) {
                                    int i24 = saveToGallerySettingsActivity.a;
                                    if (i24 != 1) {
                                        if (i24 != 4) {
                                            if (i24 == 2) {
                                                hseVar5.setText(rf6.a0("SaveToGalleryVideoHintGroup", null, 2131745444, new Object[0]));
                                                break;
                                            }
                                        } else {
                                            hseVar5.setText(rf6.a0("SaveToGalleryVideoHintChannels", null, 2131745446, new Object[0]));
                                            break;
                                        }
                                    } else {
                                        hseVar5.setText(rf6.a0("SaveToGalleryVideoHintUser", null, 2131745443, new Object[0]));
                                        break;
                                    }
                                } else {
                                    hseVar5.setText(rf6.a0("SaveToGalleryVideoHintCurrent", null, 2131745445, new Object[0]));
                                    break;
                                }
                            }
                        }
                    } else {
                        vre vreVar2 = (vre) view4;
                        ix9 j0 = saveToGallerySettingsActivity.j0();
                        if (i != saveToGallerySettingsActivity.e) {
                            vreVar2.f(rf6.M0(2131745442, null), j0.b, false);
                            int i25 = ave.Rj;
                            vreVar2.c(saveToGallerySettingsActivity.getThemedColor(i25), R.drawable.msg_filled_data_videos);
                            saveToGallerySettingsActivity.i0(vreVar2, i25);
                            break;
                        } else {
                            vreVar2.f(rf6.M0(2131745449, null), j0.a, true);
                            int i26 = ave.Uj;
                            vreVar2.c(saveToGallerySettingsActivity.getThemedColor(i26), R.drawable.msg_filled_data_photos);
                            saveToGallerySettingsActivity.i0(vreVar2, i26);
                            break;
                        }
                    }
                } else {
                    ((rre) view4).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
                    break;
                }
                break;
            case 8:
                l6f l6fVar = (l6f) this.e;
                ArrayList arrayList6 = l6fVar.b;
                long j3 = l6fVar.a;
                int i27 = rc9Var.f;
                View view5 = rc9Var.a;
                if (i27 != 0) {
                    if (i27 == 3) {
                        j6f j6fVar = (j6f) view5;
                        j6fVar.setCurrentDialogId(-j3);
                        j6fVar.e5 = i != arrayList6.size() - 1 || l6fVar.R.Z0();
                        j6fVar.f5 = i;
                        break;
                    }
                } else {
                    fyb fybVar = ((g6f) l6fVar.b.get(i)).c;
                    int i28 = i + 1;
                    fyb fybVar2 = i28 < l6fVar.b.size() ? ((g6f) l6fVar.b.get(i28)).c : null;
                    j6f j6fVar2 = (j6f) view5;
                    fac facVar = fybVar.topMessage;
                    fyb fybVar3 = j6fVar2.Q;
                    int i29 = fybVar3 == null ? 0 : fybVar3.id;
                    int i30 = fybVar.id;
                    boolean z10 = i29 == i30 && j6fVar2.f5 == i && l6fVar.K;
                    if (facVar != null) {
                        i5 = ((e) l6fVar).currentAccount;
                        z77 z77Var = new z77(i5, facVar, false, false);
                        if (!l6fVar.getMessagesController().F2(-j3)) {
                            boolean z11 = z10;
                            i4 = i30;
                            j6fVar2.d0(fybVar, -j3, z77Var, l6fVar.isInPreviewMode(), z11);
                            j6fVar2 = j6fVar2;
                            z3 = z11;
                            j6fVar2.e5 = i != arrayList6.size() - 1 || l6fVar.R.Z0();
                            boolean z12 = fybVar.pinned;
                            j6fVar2.x2 = z12 && (fybVar2 == null || !fybVar2.pinned);
                            j6fVar2.setPinForced(z12 && !fybVar.hidden);
                            j6fVar2.f5 = i;
                            if (!l6fVar.getMessagesController().F2(-j3)) {
                                j6fVar2.setTopicIcon(fybVar);
                            }
                            j6fVar2.a0(l6fVar.e0.contains(Integer.valueOf(i4)), z3);
                            j6fVar2.setDialogSelected(l6fVar.U0 != ((long) i4));
                            j6fVar2.Y(l6fVar.f0, true);
                            break;
                        } else {
                            j6fVar2.t0 = true;
                            j6fVar2.x = true;
                            j6fVar2.Q = fybVar;
                            j6fVar2.L = (byte) 72;
                            j6fVar2.a0 = 42.0f;
                            j6fVar2.M = (byte) 72;
                            j6fVar2.N = (byte) 78;
                            j6fVar2.b0(nth.n(fybVar.from_id), z77Var, facVar.date, false, false);
                            j6fVar2.v0 = true;
                            j6fVar2.w2 = i28 < b();
                        }
                    }
                    z3 = z10;
                    i4 = i30;
                    if (!l6fVar.getMessagesController().F2(-j3)) {
                    }
                    j6fVar2.a0(l6fVar.e0.contains(Integer.valueOf(i4)), z3);
                    j6fVar2.setDialogSelected(l6fVar.U0 != ((long) i4));
                    j6fVar2.Y(l6fVar.f0, true);
                }
                break;
            default:
                o6f o6fVar = (o6f) this.e;
                ArrayList arrayList7 = o6fVar.d;
                if (((n6f) arrayList7.get(i)).a == 2) {
                    z4f z4fVar = (z4f) rc9Var.a;
                    long j4 = o6fVar.c;
                    fyb fybVar4 = ((n6f) arrayList7.get(i)).c;
                    wf0 wf0Var = z4fVar.b;
                    xq4.p(wf0Var, fybVar4, false, false, null);
                    if (wf0Var != null && wf0Var.getImageReceiver() != null && (wf0Var.getImageReceiver().s() instanceof wq4)) {
                        ((wq4) wf0Var.getImageReceiver().s()).a(ave.v0(null, ave.W8, false));
                    }
                    z4fVar.c.setText(fybVar4.title);
                    TextView textView = z4fVar.d;
                    gg7 w1 = gg7.w1(zhf.w0);
                    long j5 = fybVar4.id;
                    if (w1.getMessagesController().t2(j4, j5, null)) {
                        int i31 = w1.c4.getInt("notifyuntil_" + vu7.r(j4, j5, false), 0);
                        M0 = i31 >= w1.getConnectionsManager().getCurrentTime() ? rf6.a0("NotificationsMutedForHint", null, 2131747432, rf6.c0(i31)) : rf6.M0(2131747433, null);
                    } else {
                        M0 = rf6.M0(2131747388, null);
                    }
                    textView.setText(M0);
                    z4fVar.a = i == arrayList7.size() - 1 || ((n6f) arrayList7.get(i + 1)).a == 2;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v118, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, z4f] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, m93] */
    /* JADX WARN: Type inference failed for: r11v0, types: [wue] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        wue wueVar;
        wue wueVar2;
        KeyEvent.Callback callback;
        View hseVar;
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
        View zb6Var = null;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                wue wueVar3 = k93Var.r2;
                if (i == 0) {
                    Context context = k93Var.getContext();
                    int[] iArr = n93.s;
                    h93 h93Var = new h93(this, context, iArr.length, iArr, n93.w);
                    k93Var.y3 = h93Var;
                    h93Var.setInterceptTouch(false);
                    View view8 = k93Var.y3;
                    view8.setTag(-33024);
                    view = view8;
                } else if (i == 1) {
                    Context context2 = k93Var.getContext();
                    ?? m93Var = new m93(context2);
                    TextView textView = new TextView(context2);
                    m93Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    bwe.X(textView, ave.s6, null);
                    m93Var.addView(textView, g2i.d(-1, -2.0f, ws7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    m93Var.setTag(-33024);
                    view = m93Var;
                } else if (i == 3) {
                    view = new hse(k93Var.getContext());
                } else if (i == 4) {
                    View xi5Var = new xi5(k93Var.getContext());
                    bwe.h(ave.X5, wueVar3, xi5Var);
                    view = xi5Var;
                } else if (i != 5) {
                    byte b5 = 6;
                    if (i == 6) {
                        l93 l93Var = new l93(k93Var.getContext());
                        l93Var.a = new Path();
                        Paint paint = new Paint(1);
                        l93Var.b = paint;
                        l93Var.c = true;
                        paint.setShadowLayer(pm.M(1.0f), 0.0f, pm.M(-0.66f), 251658240);
                        paint.setColor(ave.v0(null, ave.X5, false));
                        view = l93Var;
                    } else if (i != 7) {
                        view = new d93(k93Var.z3, k93Var.getContext());
                    } else {
                        View b72Var = new b72(k93Var.getContext(), b5);
                        int i5 = ave.X5;
                        int i6 = k93.A3;
                        bwe.h(i5, k93Var.r2, b72Var);
                        view = b72Var;
                    }
                } else {
                    rre rreVar = new rre(k93Var.getContext());
                    bwe.W(rreVar.getTextView(), ave.j7, wueVar3);
                    bwe.h(ave.X5, wueVar3, rreVar);
                    view = rreVar;
                }
                return new bb9(view);
            case 1:
                pt ptVar = (pt) obj;
                return new bb9(i == 0 ? new xi5(ptVar.getParentActivity()) : i == 1 ? new vre(ptVar.getParentActivity()) : new hse(ptVar.getParentActivity()));
            case 2:
                zp0 zp0Var = (zp0) obj;
                switch (i) {
                    case 0:
                        view2 = new o4b(zp0Var.getParentActivity(), 2);
                        break;
                    case 1:
                    case 16:
                        nl1 nl1Var = new nl1(zp0Var.getParentActivity(), null);
                        nl1Var.setPadding(nl1Var.getPaddingLeft(), pm.M(16.0f), nl1Var.getRight(), pm.M(16.0f));
                        view2 = nl1Var;
                        break;
                    case 2:
                        view2 = new iga(viewGroup.getContext(), 0, 0);
                        break;
                    case 3:
                        w86 w86Var = new w86(zp0Var.getParentActivity(), zp0Var, null, false, false);
                        w86Var.d.setVisibility(8);
                        w86Var.a.setGravity(17);
                        w86Var.h.setVisibility(8);
                        w86Var.w.setVisibility(8);
                        w86Var.setPadding(pm.M(11.0f), 0, pm.M(11.0f), pm.M(24.0f));
                        view2 = w86Var;
                        break;
                    case 4:
                    default:
                        scg.a();
                        return null;
                    case 5:
                        view2 = new e25(zp0Var.getParentActivity());
                        break;
                    case 6:
                        Context context3 = viewGroup.getContext();
                        wueVar = ((e) zp0Var).resourceProvider;
                        view2 = new hse(20, wueVar, context3);
                        break;
                    case 7:
                        view2 = new gm4(zp0Var.getParentActivity(), 8, (byte) 0);
                        break;
                    case 8:
                        c6 c6Var = new c6(zp0Var.getParentActivity(), b2);
                        TextView textView2 = new TextView(zp0Var.getParentActivity());
                        of4.v(14.0f, gd2.V(zp0Var.m0) ? 2131747770 : 2131747771, 1, textView2, null);
                        bwe.X(textView2, ave.s6, null);
                        textView2.setGravity(17);
                        c6Var.addView(textView2, g2i.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                        view2 = c6Var;
                        break;
                    case 9:
                        up0 up0Var = new up0(zp0Var.getParentActivity(), r11, b3);
                        up0Var.a(ave.p6, ave.o6);
                        view2 = up0Var;
                        break;
                    case 10:
                        rre rreVar2 = new rre(zp0Var.getParentActivity());
                        rreVar2.o(R.drawable.msg_gift_premium, rf6.a0(null, null, 2131753467, new Object[0]), false);
                        rreVar2.s = 64;
                        int i7 = ave.k6;
                        rreVar2.g(i7, i7);
                        view2 = rreVar2;
                        break;
                    case 11:
                        view2 = new g25(zp0Var.getParentActivity());
                        break;
                    case 12:
                        nl1 nl1Var2 = new nl1(zp0Var.getParentActivity(), null);
                        nl1Var2.setPadding(nl1Var2.getPaddingLeft(), pm.M(16.0f), nl1Var2.getRight(), pm.M(8.0f));
                        view2 = nl1Var2;
                        break;
                    case 13:
                        Activity parentActivity = zp0Var.getParentActivity();
                        wueVar2 = ((e) zp0Var).resourceProvider;
                        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, wueVar2);
                        zp0Var.Z = scrollSlidingTextTabStrip;
                        int i8 = ave.oi;
                        int i9 = ave.ni;
                        scrollSlidingTextTabStrip.P = i8;
                        scrollSlidingTextTabStrip.Q = i9;
                        scrollSlidingTextTabStrip.updateColors();
                        zp0Var.Z.setCompactPills(true);
                        o2a o2aVar = new o2a(this, zp0Var.getParentActivity());
                        zp0Var.Z.setDelegate(new tq9((Object) this, (byte) 11));
                        o2aVar.addView(zp0Var.Z, g2i.c(48.0f, -2));
                        view2 = o2aVar;
                        break;
                    case 14:
                        view2 = zp0Var.v0(zp0Var.getParentActivity());
                        break;
                    case 15:
                        wb wbVar = new wb(b2, zp0Var.getParentActivity(), this);
                        wbVar.setTag(-33024);
                        view2 = wbVar;
                        break;
                }
                return zo6.j(view2, view2, -1, -2);
            case 3:
                if (i != 1) {
                    if (i == 2) {
                        whf whfVar = new whf(4, 0, null, viewGroup.getContext(), false, false);
                        bwe.h(ave.X5, null, whfVar);
                        r11 = whfVar;
                    } else if (i == 3) {
                        callback = new iga(viewGroup.getContext(), (dd8) null);
                    } else if (i == 4) {
                        rre rreVar3 = new rre(viewGroup.getContext());
                        rreVar3.k(rf6.M0(2131747447, null), false);
                        rreVar3.g(-1, ave.j7);
                        bwe.h(ave.X5, null, rreVar3);
                        callback = rreVar3;
                    }
                    return zo6.j(r11, r11, -1, -2);
                }
                rre rreVar4 = new rre(viewGroup.getContext());
                rreVar4.o(R.drawable.msg_contact_add, rf6.M0(2131747455, null), true);
                rreVar4.g(ave.p6, ave.o6);
                bwe.h(ave.X5, null, rreVar4);
                callback = rreVar4;
                r11 = callback;
                return zo6.j(r11, r11, -1, -2);
            case 4:
                ph4 ph4Var = (ph4) obj;
                if (i == 8) {
                    hseVar = new mh4(ph4Var.getContext());
                    bwe.h(ave.b5, null, hseVar);
                } else if (i == 7) {
                    hseVar = new oh4(this, ph4Var.getContext(), ph4Var.a, ph4Var.S1.a);
                    bwe.h(ave.b5, null, hseVar);
                } else if (i == 6 || i == 3) {
                    hseVar = new hse(ph4Var.getContext());
                    bwe.h(ave.U6, null, hseVar);
                } else {
                    hseVar = new ke(ph4Var, ph4Var.getContext());
                }
                return new bb9(hseVar);
            case 5:
                ac6 ac6Var = (ac6) obj;
                Context context4 = viewGroup.getContext();
                if (i == 0) {
                    zb6Var = new xi5(context4);
                } else if (i == 1) {
                    zb6Var = new yb6(ac6Var, context4);
                } else if (i == 2) {
                    zb6Var = new tb6(context4);
                } else if (i == 3 || i == 4) {
                    zb6Var = new zb6(ac6Var, context4);
                } else if (i == 5) {
                    zb6Var = new rre(23, null, context4, false, true);
                }
                return new bb9(zb6Var);
            case 6:
                c99 c99Var = (c99) obj;
                if (i == 1) {
                    c99Var.V = new FrameLayout(c99Var.getContext());
                    lq8 lq8Var = new lq8(0, null, c99Var.getContext());
                    c99Var.y0 = lq8Var;
                    int v0 = ave.v0(null, ave.z8, false);
                    int i10 = ave.b5;
                    lq8Var.setColor(en2.f(0.7f, v0, ave.v0(null, i10, false)));
                    bwe.s(c99Var.y0, i10, null, PorterDuff.Mode.MULTIPLY);
                    c99Var.y0.setScaleX(0.0f);
                    c99Var.y0.setScaleY(0.0f);
                    c99Var.y0.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
                    c99Var.V.addView(c99Var.y0, g2i.e(26, 26, 17));
                    c99Var.y0.setOnClickListener(new View.OnClickListener(this) { // from class: s89
                        public final /* synthetic */ i93 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view9) {
                            byte b6 = b3;
                            i93 i93Var = this.b;
                            switch (b6) {
                                case 0:
                                    view9.getLocationOnScreen(new int[2]);
                                    c99 c99Var2 = (c99) i93Var.e;
                                    view9.getMeasuredWidth();
                                    view9.getMeasuredHeight();
                                    new gq8(c99Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((c99) i93Var.e).o();
                                    break;
                            }
                        }
                    });
                    view3 = c99Var.V;
                } else if (i != 2) {
                    view3 = new a99(c99Var, c99Var.getContext());
                } else {
                    c99Var.W = new o2a(c99Var, c99Var.getContext());
                    q53 q53Var = new q53(c99Var, c99Var.getContext());
                    c99Var.z0 = q53Var;
                    q53Var.setImageResource(R.drawable.msg_reactions_expand);
                    c99Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b6 = c99Var.Q0;
                    if (b6 == 1 || b6 == 2 || b6 == 4) {
                        c99Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        bwe.s(c99Var.z0, ave.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    q53 q53Var2 = c99Var.z0;
                    int M = pm.M(28.0f);
                    int i11 = ave.c6;
                    bwe.R(q53Var2, ave.g0(M, 0, en2.p(ave.v0(null, i11, false), 40)), null, bwe.g(i11, 40), null);
                    c99Var.z0.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
                    c99Var.z0.setContentDescription(rf6.M0(2131754879, null));
                    c99Var.W.addView(c99Var.z0, g2i.e(30, 30, 17));
                    c99Var.z0.setOnClickListener(new View.OnClickListener(this) { // from class: s89
                        public final /* synthetic */ i93 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view9) {
                            byte b62 = b4;
                            i93 i93Var = this.b;
                            switch (b62) {
                                case 0:
                                    view9.getLocationOnScreen(new int[2]);
                                    c99 c99Var2 = (c99) i93Var.e;
                                    view9.getMeasuredWidth();
                                    view9.getMeasuredHeight();
                                    new gq8(c99Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((c99) i93Var.e).o();
                                    break;
                            }
                        }
                    });
                    view3 = c99Var.W;
                }
                int topOffset = ((c99Var.getLayoutParams().height - ((int) c99Var.getTopOffset())) - c99Var.getPaddingTop()) - c99Var.getPaddingBottom();
                view3.setLayoutParams(new dc9(topOffset - pm.M(12.0f), topOffset));
                return new bb9(view3);
            case 7:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                switch (i) {
                    case 1:
                        rre rreVar5 = new rre(viewGroup.getContext());
                        rreVar5.o(R.drawable.msg_contact_add, rf6.M0(2131747455, null), true);
                        rreVar5.g(ave.p6, ave.o6);
                        bwe.h(ave.X5, null, rreVar5);
                        view4 = rreVar5;
                        view7 = view4;
                        break;
                    case 2:
                        whf whfVar2 = new whf(4, 0, null, viewGroup.getContext(), false, false);
                        bwe.h(ave.X5, null, whfVar2);
                        view7 = whfVar2;
                        break;
                    case 3:
                        view4 = new iga(viewGroup.getContext(), (dd8) null);
                        view7 = view4;
                        break;
                    case 4:
                        rre rreVar6 = new rre(viewGroup.getContext());
                        rreVar6.k(rf6.M0(2131747447, null), false);
                        rreVar6.g(-1, ave.j7);
                        bwe.h(ave.X5, null, rreVar6);
                        view4 = rreVar6;
                        view7 = view4;
                        break;
                    case 5:
                        View xi5Var2 = new xi5(viewGroup.getContext());
                        bwe.h(ave.X5, null, xi5Var2);
                        view4 = xi5Var2;
                        view7 = view4;
                        break;
                    case 6:
                        View vreVar = new vre(viewGroup.getContext());
                        bwe.h(ave.X5, null, vreVar);
                        view4 = vreVar;
                        view7 = view4;
                        break;
                    case 7:
                        view7 = new hse(viewGroup.getContext());
                        break;
                    case 8:
                        ?? linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                        linearLayout.setOrientation(1);
                        v2a v2aVar = new v2a(saveToGallerySettingsActivity.getParentActivity());
                        FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                        gx9 gx9Var = new gx9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        gx9Var.setTextSize(pm.M(13.0f));
                        gx9Var.setText(pm.j0(524288L, true, false));
                        frameLayout.addView(gx9Var, g2i.e(-2, -2, 83));
                        gx9 gx9Var2 = new gx9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        gx9Var2.setTextSize(pm.M(13.0f));
                        frameLayout.addView(gx9Var2, g2i.e(-2, -2, 81));
                        gx9 gx9Var3 = new gx9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        gx9Var3.setTextSize(pm.M(13.0f));
                        long j = 4194304000L;
                        gx9Var3.setText(pm.j0(4194304000L, true, false));
                        frameLayout.addView(gx9Var3, g2i.e(-2, -2, 85));
                        linearLayout.addView(frameLayout, g2i.t(-1, 20, 0, 21, 10, 21, 0));
                        linearLayout.addView(v2aVar, g2i.t(-1, 38, 0, 5, 0, 5, 4));
                        long j2 = saveToGallerySettingsActivity.j0().c;
                        if (j2 >= 0 && j2 <= 4194304000L) {
                            j = j2;
                        }
                        v2aVar.setReportChanges(true);
                        v2aVar.setDelegate(new hm2((byte) 17, this, v2aVar, gx9Var, gx9Var2, gx9Var3, false));
                        v2aVar.setProgress(((float) j) > 7.340032E7f ? c50.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                        v2aVar.y.n(false, v2aVar.getProgress());
                        bwe.h(ave.X5, null, linearLayout);
                        view7 = linearLayout;
                        break;
                    case 9:
                        vhf vhfVar = new vhf(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                        if (nth.D(saveToGallerySettingsActivity.b)) {
                            i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                            O0 = gg7.w1(i3).b2(Long.valueOf(saveToGallerySettingsActivity.b));
                        } else {
                            i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                            O0 = gg7.w1(i2).O0(Long.valueOf(-saveToGallerySettingsActivity.b));
                        }
                        vhfVar.a(null, O0);
                        bwe.h(ave.X5, saveToGallerySettingsActivity.getResourceProvider(), vhfVar);
                        view4 = vhfVar;
                        view7 = view4;
                        break;
                    case 10:
                        view4 = new iga(viewGroup.getContext(), (dd8) null);
                        view7 = view4;
                        break;
                }
                return zo6.j(view7, view7, -1, -2);
            case 8:
                l6f l6fVar = (l6f) obj;
                if (i != 0 && i != 3) {
                    if (i == 2) {
                        i91 i91Var = new i91(this, l6fVar.getParentActivity());
                        l6fVar.I0 = i91Var;
                        return new bb9(i91Var);
                    }
                    zm4 zm4Var = new zm4(viewGroup.getContext(), null);
                    zm4Var.setViewType(24);
                    zm4Var.setIsSingleCell(true);
                    zm4Var.x = true;
                    return new bb9(zm4Var);
                }
                j6f j6fVar = new j6f(l6fVar, viewGroup.getContext(), false);
                if (i == 3) {
                    i4 = ((e) l6fVar).currentAccount;
                    boolean x = iif.x(gg7.w1(i4).b2(Long.valueOf(-l6fVar.a)));
                    j6fVar.setForumIcon(xq4.d(uq4.k[0], ""));
                    j6fVar.setTitleOverride(rf6.M0(!x ? 2131753021 : 2131753023, null));
                    j6fVar.setCustomMessage(rf6.M0(!x ? 2131753022 : 2131753024, null));
                }
                z = ((e) l6fVar).inPreviewMode;
                j6fVar.n0 = z;
                j6fVar.setArchivedPullAnimation(l6fVar.x);
                return new bb9(j6fVar);
            default:
                if (i == 1) {
                    rre rreVar7 = new rre(viewGroup.getContext());
                    rreVar7.o(R.drawable.msg_contact_add, rf6.M0(2131747455, null), true);
                    rreVar7.g(ave.p6, ave.o6);
                    bwe.h(ave.X5, null, rreVar7);
                    view5 = rreVar7;
                } else if (i == 2) {
                    Context context5 = viewGroup.getContext();
                    ?? z4fVar = new z4f(context5);
                    wf0 wf0Var = new wf0(context5);
                    z4fVar.b = wf0Var;
                    z4fVar.addView(wf0Var, g2i.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context5);
                    z4fVar.c = textView3;
                    of4.x(textView3, ave.A6, null, 1, 16.0f);
                    textView3.setMaxLines(1);
                    z4fVar.addView(textView3, g2i.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                    TextView textView4 = new TextView(context5);
                    z4fVar.d = textView4;
                    bwe.X(textView4, ave.s6, null);
                    textView4.setTextSize(1, 14.0f);
                    z4fVar.addView(textView4, g2i.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                    bwe.h(ave.X5, null, z4fVar);
                    view5 = z4fVar;
                } else {
                    if (i != 3) {
                        if (i == 4) {
                            rre rreVar8 = new rre(viewGroup.getContext());
                            rreVar8.k(rf6.M0(2131747447, null), false);
                            rreVar8.g(-1, ave.j7);
                            bwe.h(ave.X5, null, rreVar8);
                            view5 = rreVar8;
                        }
                        return zo6.j(view6, view6, -1, -2);
                    }
                    view5 = new iga(viewGroup.getContext(), (dd8) null);
                }
                view6 = view5;
                return zo6.j(view6, view6, -1, -2);
        }
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        int b;
        switch (this.d) {
            case 6:
                ArrayList arrayList = ((c99) this.e).d;
                int i = rc9Var.f;
                if ((i == 0 || i == 3) && (b = rc9Var.b()) >= 0 && b < arrayList.size()) {
                    ((a99) rc9Var.a).f(((t89) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
