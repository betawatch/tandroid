// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b09 extends qb9 {
    public final Context c;
    public final /* synthetic */ d09 d;

    public b09(d09 d09Var, Context context) {
        this.d = d09Var;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int b = rc9Var.b();
        d09 d09Var = this.d;
        if (b == d09Var.J) {
            return d09Var.r;
        }
        if (rc9Var.b() == d09Var.b0) {
            return true;
        }
        switch (rc9Var.f) {
        }
        return d09Var.r;
    }

    @Override // vb9
    public final int b() {
        return this.d.d0;
    }

    @Override // vb9
    public final int d(int i) {
        d09 d09Var = this.d;
        if (i == d09Var.x || i == d09Var.P || i == d09Var.Y || i == d09Var.U) {
            return 0;
        }
        if (i == d09Var.K || i == d09Var.L || i == d09Var.N || i == d09Var.M || i == d09Var.V || i == d09Var.W || i == d09Var.b0) {
            return 1;
        }
        if (i == d09Var.S || i == d09Var.a0 || i == d09Var.O || i == d09Var.X) {
            return 2;
        }
        if (i == d09Var.Z) {
            return 3;
        }
        if (i == d09Var.Q || i == d09Var.R) {
            return 4;
        }
        if (i == d09Var.y) {
            return 5;
        }
        if (i == d09Var.H || i == d09Var.c0) {
            return 6;
        }
        return (i == d09Var.I || i == d09Var.J || i == d09Var.T) ? 7 : 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject O0;
        int i6;
        int i7;
        d09 d09Var = this.d;
        wue wueVar = d09Var.e;
        long j = d09Var.h;
        long j2 = d09Var.f;
        int i8 = rc9Var.f;
        View view = rc9Var.a;
        switch (i8) {
            case 0:
                xi5 xi5Var = (xi5) view;
                if (i != d09Var.x) {
                    if (i != d09Var.P) {
                        if (i != d09Var.Y) {
                            if (i == d09Var.U) {
                                xi5Var.setText(rf6.M0(2131742687, null));
                                break;
                            }
                        } else {
                            xi5Var.setText(rf6.M0(2131747436, null));
                            break;
                        }
                    } else {
                        xi5Var.setText(rf6.M0(2131746170, null));
                        break;
                    }
                } else {
                    xi5Var.setText(rf6.M0(2131750354, null));
                    break;
                }
                break;
            case 1:
                pte pteVar = (pte) view;
                String r = vu7.r(j2, j, false);
                i2 = ((e) d09Var).currentAccount;
                SharedPreferences sharedPreferences = gg7.w1(i2).c4;
                if (i != d09Var.b0) {
                    bwe.X(pteVar.getTextView(), ave.A6, wueVar);
                    if (i != d09Var.K) {
                        if (i != d09Var.V) {
                            if (i != d09Var.L) {
                                if (i != d09Var.N) {
                                    if (i != d09Var.M) {
                                        if (i == d09Var.W) {
                                            int i9 = zo6.i("calls_vibrate_", r, sharedPreferences, 0);
                                            if (i9 != 0 && i9 != 4) {
                                                if (i9 != 1) {
                                                    if (i9 != 2) {
                                                        if (i9 == 3) {
                                                            pteVar.c(rf6.M0(2131743027, null), rf6.M0(2131748329, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        pteVar.c(rf6.M0(2131743027, null), rf6.M0(2131743025, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    pteVar.c(rf6.M0(2131743027, null), rf6.M0(2131744889, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                pteVar.c(rf6.M0(2131743027, null), rf6.M0(2131743026, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int i10 = zo6.i("smart_max_count_", r, sharedPreferences, 2);
                                        int i11 = zo6.i("smart_delay_", r, sharedPreferences, ws7.J2);
                                        if (i10 != 0) {
                                            pteVar.c(rf6.M0(2131744792, null), rf6.a0("SmartNotificationsInfo", null, 2131744790, Integer.valueOf(i10), rf6.G(i11 / 60, "Minutes", new Object[0])), false, d09Var.N != -1);
                                            break;
                                        } else {
                                            pteVar.c(rf6.M0(2131744792, null), rf6.M0(2131744791, null), false, d09Var.N != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int i12 = zo6.i("priority_", r, sharedPreferences, 3);
                                    if (i12 != 0) {
                                        if (i12 != 1 && i12 != 2) {
                                            if (i12 != 3) {
                                                if (i12 != 4) {
                                                    if (i12 == 5) {
                                                        pteVar.c(rf6.M0(2131747438, null), rf6.M0(2131747413, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    pteVar.c(rf6.M0(2131747438, null), rf6.M0(2131747414, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                pteVar.c(rf6.M0(2131747438, null), rf6.M0(2131747412, null), false, false);
                                                break;
                                            }
                                        } else {
                                            pteVar.c(rf6.M0(2131747438, null), rf6.M0(2131747411, null), false, false);
                                            break;
                                        }
                                    } else {
                                        pteVar.c(rf6.M0(2131747438, null), rf6.M0(2131747415, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int i13 = zo6.i("vibrate_", r, sharedPreferences, 0);
                                if (i13 != 0 && i13 != 4) {
                                    if (i13 != 1) {
                                        if (i13 != 2) {
                                            if (i13 == 3) {
                                                String M0 = rf6.M0(2131743027, null);
                                                String M02 = rf6.M0(2131748329, null);
                                                if (d09Var.M == -1 && d09Var.N == -1) {
                                                    r11 = false;
                                                }
                                                pteVar.c(M0, M02, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M03 = rf6.M0(2131743027, null);
                                            String M04 = rf6.M0(2131743025, null);
                                            if (d09Var.M == -1 && d09Var.N == -1) {
                                                r11 = false;
                                            }
                                            pteVar.c(M03, M04, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M05 = rf6.M0(2131743027, null);
                                        String M06 = rf6.M0(2131744889, null);
                                        if (d09Var.M == -1 && d09Var.N == -1) {
                                            r11 = false;
                                        }
                                        pteVar.c(M05, M06, false, r11);
                                        break;
                                    }
                                } else {
                                    String M07 = rf6.M0(2131743027, null);
                                    String M08 = rf6.M0(2131743026, null);
                                    if (d09Var.M == -1 && d09Var.N == -1) {
                                        r11 = false;
                                    }
                                    pteVar.c(M07, M08, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(c50.i("ringtone_", r), rf6.M0(2131751522, null));
                            if (string.equals("NoSound")) {
                                string = rf6.M0(2131747687, null);
                            }
                            pteVar.c(rf6.M0(2131742649, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(c50.i("sound_", r), rf6.M0(2131744772, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + r, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = d09Var.getMediaDataController().D0.c(j3);
                            string2 = c == null ? rf6.M0(2131751602, null) : ov7.n0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = rf6.M0(2131747687, null);
                        } else if (string2.equals("Default")) {
                            string2 = rf6.M0(2131744772, null);
                        }
                        pteVar.c(rf6.M0(2131744775, null), string2, false, true);
                        break;
                    }
                } else {
                    pteVar.b(rf6.M0(2131745632, null), false);
                    bwe.X(pteVar.getTextView(), ave.k7, wueVar);
                    break;
                }
                break;
            case 2:
                hse hseVar = (hse) view;
                hseVar.setFixedSize(0);
                if (i != d09Var.S) {
                    if (i != d09Var.a0) {
                        if (i != d09Var.O) {
                            if (i == d09Var.X) {
                                hseVar.setText(rf6.M0(2131742652, null));
                                break;
                            }
                        } else if (d09Var.N != -1) {
                            hseVar.setText(rf6.M0(2131746402, null));
                            break;
                        } else {
                            hseVar.setText("");
                            break;
                        }
                    } else {
                        hseVar.setText(rf6.M0(2131747434, null));
                        break;
                    }
                } else {
                    hseVar.setText(rf6.M0(2131746169, null));
                    break;
                }
                break;
            case 3:
                xre xreVar = (xre) view;
                String r2 = vu7.r(j2, j, false);
                i3 = ((e) d09Var).currentAccount;
                SharedPreferences sharedPreferences2 = gg7.w1(i3).c4;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(r2);
                int i14 = sharedPreferences2.contains(sb.toString()) ? zo6.i("color_", r2, sharedPreferences2, -16776961) : nth.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i15 = 0;
                while (true) {
                    if (i15 < 9) {
                        if (xre.f[i15] == i14) {
                            i14 = xre.e[i15];
                        } else {
                            i15++;
                        }
                    }
                }
                xreVar.b(i14, rf6.M0(2131747435, null), false);
                break;
            case 4:
                h79 h79Var = (h79) view;
                i4 = ((e) d09Var).currentAccount;
                SharedPreferences sharedPreferences3 = gg7.w1(i4).c4;
                int i16 = zo6.i("popup_", vu7.r(j2, j, false), sharedPreferences3, 0);
                if (i16 == 0) {
                    i16 = sharedPreferences3.getInt(nth.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != d09Var.Q) {
                    if (i == d09Var.R) {
                        h79Var.c(rf6.M0(2131746631, null), i16 == 2, false);
                        h79Var.setTag(2);
                        break;
                    }
                } else {
                    h79Var.c(rf6.M0(2131746630, null), i16 == 1, true);
                    h79Var.setTag(1);
                    break;
                }
                break;
            case 5:
                vhf vhfVar = (vhf) view;
                if (nth.D(j2)) {
                    i6 = ((e) d09Var).currentAccount;
                    O0 = gg7.w1(i6).b2(Long.valueOf(j2));
                } else {
                    i5 = ((e) d09Var).currentAccount;
                    O0 = gg7.w1(i5).O0(Long.valueOf(-j2));
                }
                vhfVar.a(null, O0);
                break;
            case 6:
                iga igaVar = (iga) view;
                boolean z = i > 0;
                r11 = i < d09Var.d0 - 1;
                if (igaVar.c != z || igaVar.d != r11) {
                    igaVar.c = z;
                    igaVar.d = r11;
                    int i17 = igaVar.b;
                    if (i17 != 0) {
                        igaVar.setBackgroundColor(i17);
                        break;
                    } else {
                        igaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                vre vreVar = (vre) view;
                i7 = ((e) d09Var).currentAccount;
                SharedPreferences sharedPreferences4 = gg7.w1(i7).c4;
                if (i != d09Var.I) {
                    if (i != d09Var.J) {
                        if (i == d09Var.T) {
                            String i18 = c50.i("stories_", vu7.r(j2, j, false));
                            if (d09Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            vreVar.f(rf6.M0(2131744162, null), sharedPreferences4.getBoolean(i18, r12), true);
                            break;
                        }
                    } else {
                        String r3 = vu7.r(j2, j, false);
                        vreVar.f(rf6.M0(2131748143, null), sharedPreferences4.getBoolean("content_preview_" + r3, true), true);
                        break;
                    }
                } else {
                    vreVar.f(rf6.M0(2131747456, null), d09Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View xi5Var;
        wue wueVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                xi5Var = new xi5(context, wueVar);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
            case 1:
                xi5Var = new pte(0, wueVar, context);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
            case 2:
                xi5Var = new hse(context, wueVar);
                break;
            case 3:
                xi5Var = new xre(context, wueVar);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
            case 4:
                xi5Var = new h79(context, wueVar);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
            case 5:
                xi5Var = new vhf(context, wueVar);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
            case 6:
                xi5Var = new iga(context, (dd8) null);
                break;
            default:
                xi5Var = new vre(context, wueVar);
                bwe.h(ave.X5, wueVar, xi5Var);
                break;
        }
        return zo6.j(xi5Var, xi5Var, -1, -2);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        int i = rc9Var.f;
        View view = rc9Var.a;
        d09 d09Var = this.d;
        if (i == 0) {
            ((xi5) view).a(null, d09Var.r);
            return;
        }
        if (i == 1) {
            pte pteVar = (pte) view;
            if (rc9Var.b() == d09Var.b0) {
                pteVar.a(null, true);
                return;
            } else {
                pteVar.a(null, d09Var.r);
                return;
            }
        }
        if (i == 2) {
            ((hse) view).c(null, d09Var.r);
            return;
        }
        if (i == 3) {
            ((xre) view).a(null, d09Var.r);
            return;
        }
        if (i == 4) {
            ((h79) view).b(null, d09Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        vre vreVar = (vre) view;
        if (rc9Var.b() == d09Var.J) {
            vreVar.e(null, d09Var.r);
        } else if (rc9Var.b() == d09Var.T) {
            vreVar.e(null, d09Var.r);
        } else {
            vreVar.e(null, true);
        }
    }
}
