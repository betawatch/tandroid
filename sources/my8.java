// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class my8 extends qa9 {
    public final Context c;
    public final /* synthetic */ oy8 d;

    public my8(oy8 oy8Var, Context context) {
        this.d = oy8Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int b = ub9Var.b();
        oy8 oy8Var = this.d;
        if (b == oy8Var.G) {
            return oy8Var.r;
        }
        if (ub9Var.b() == oy8Var.Y) {
            return true;
        }
        switch (ub9Var.f) {
        }
        return oy8Var.r;
    }

    @Override // xa9
    public final int b() {
        return this.d.a0;
    }

    @Override // xa9
    public final int d(int i) {
        oy8 oy8Var = this.d;
        if (i == oy8Var.x || i == oy8Var.M || i == oy8Var.V || i == oy8Var.R) {
            return 0;
        }
        if (i == oy8Var.H || i == oy8Var.I || i == oy8Var.K || i == oy8Var.J || i == oy8Var.S || i == oy8Var.T || i == oy8Var.Y) {
            return 1;
        }
        if (i == oy8Var.P || i == oy8Var.X || i == oy8Var.L || i == oy8Var.U) {
            return 2;
        }
        if (i == oy8Var.W) {
            return 3;
        }
        if (i == oy8Var.N || i == oy8Var.O) {
            return 4;
        }
        if (i == oy8Var.y) {
            return 5;
        }
        if (i == oy8Var.E || i == oy8Var.Z) {
            return 6;
        }
        return (i == oy8Var.F || i == oy8Var.G || i == oy8Var.Q) ? 7 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        oy8 oy8Var = this.d;
        trb trbVar = oy8Var.e;
        long j = oy8Var.h;
        long j2 = oy8Var.f;
        int i8 = ub9Var.f;
        View view = ub9Var.a;
        switch (i8) {
            case 0:
                oh5 oh5Var = (oh5) view;
                if (i != oy8Var.x) {
                    if (i != oy8Var.M) {
                        if (i != oy8Var.V) {
                            if (i == oy8Var.R) {
                                oh5Var.setText(xd6.M0(2131742923, null));
                                break;
                            }
                        } else {
                            oh5Var.setText(xd6.M0(2131747623, null));
                            break;
                        }
                    } else {
                        oh5Var.setText(xd6.M0(2131746358, null));
                        break;
                    }
                } else {
                    oh5Var.setText(xd6.M0(2131750427, null));
                    break;
                }
                break;
            case 1:
                oqb oqbVar = (oqb) view;
                String p = ls7.p(j2, j, false);
                i2 = ((e) oy8Var).currentAccount;
                SharedPreferences sharedPreferences = ef7.s1(i2).X3;
                if (i != oy8Var.Y) {
                    vsb.X(oqbVar.getTextView(), xrb.G6, trbVar);
                    if (i != oy8Var.H) {
                        if (i != oy8Var.S) {
                            if (i != oy8Var.I) {
                                if (i != oy8Var.K) {
                                    if (i != oy8Var.J) {
                                        if (i == oy8Var.T) {
                                            int g = uv6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            oqbVar.c(xd6.M0(2131743261, null), xd6.M0(2131748469, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        oqbVar.c(xd6.M0(2131743261, null), xd6.M0(2131743259, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    oqbVar.c(xd6.M0(2131743261, null), xd6.M0(2131745086, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                oqbVar.c(xd6.M0(2131743261, null), xd6.M0(2131743260, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = uv6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = uv6.g("smart_delay_", p, sharedPreferences, lq7.J2);
                                        if (g2 != 0) {
                                            oqbVar.c(xd6.M0(2131745020, null), xd6.a0("SmartNotificationsInfo", null, 2131745018, Integer.valueOf(g2), xd6.G(g3 / 60, "Minutes", new Object[0])), false, oy8Var.K != -1);
                                            break;
                                        } else {
                                            oqbVar.c(xd6.M0(2131745020, null), xd6.M0(2131745019, null), false, oy8Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = uv6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        oqbVar.c(xd6.M0(2131747625, null), xd6.M0(2131747600, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    oqbVar.c(xd6.M0(2131747625, null), xd6.M0(2131747601, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                oqbVar.c(xd6.M0(2131747625, null), xd6.M0(2131747599, null), false, false);
                                                break;
                                            }
                                        } else {
                                            oqbVar.c(xd6.M0(2131747625, null), xd6.M0(2131747598, null), false, false);
                                            break;
                                        }
                                    } else {
                                        oqbVar.c(xd6.M0(2131747625, null), xd6.M0(2131747602, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = uv6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = xd6.M0(2131743261, null);
                                                String M03 = xd6.M0(2131748469, null);
                                                if (oy8Var.J == -1 && oy8Var.K == -1) {
                                                    r11 = false;
                                                }
                                                oqbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = xd6.M0(2131743261, null);
                                            String M05 = xd6.M0(2131743259, null);
                                            if (oy8Var.J == -1 && oy8Var.K == -1) {
                                                r11 = false;
                                            }
                                            oqbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = xd6.M0(2131743261, null);
                                        String M07 = xd6.M0(2131745086, null);
                                        if (oy8Var.J == -1 && oy8Var.K == -1) {
                                            r11 = false;
                                        }
                                        oqbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = xd6.M0(2131743261, null);
                                    String M09 = xd6.M0(2131743260, null);
                                    if (oy8Var.J == -1 && oy8Var.K == -1) {
                                        r11 = false;
                                    }
                                    oqbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(b00.i("ringtone_", p), xd6.M0(2131751556, null));
                            if (string.equals("NoSound")) {
                                string = xd6.M0(2131747874, null);
                            }
                            oqbVar.c(xd6.M0(2131742885, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(b00.i("sound_", p), xd6.M0(2131745000, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = oy8Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? xd6.M0(2131751636, null) : dt7.f0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = xd6.M0(2131747874, null);
                        } else if (string2.equals("Default")) {
                            string2 = xd6.M0(2131745000, null);
                        }
                        oqbVar.c(xd6.M0(2131745003, null), string2, false, true);
                        break;
                    }
                } else {
                    oqbVar.b(xd6.M0(2131745823, null), false);
                    vsb.X(oqbVar.getTextView(), xrb.q7, trbVar);
                    break;
                }
                break;
            case 2:
                fpb fpbVar = (fpb) view;
                fpbVar.setFixedSize(0);
                if (i != oy8Var.P) {
                    if (i != oy8Var.X) {
                        if (i != oy8Var.L) {
                            if (i == oy8Var.U) {
                                fpbVar.setText(xd6.M0(2131742888, null));
                                break;
                            }
                        } else if (oy8Var.K != -1) {
                            fpbVar.setText(xd6.M0(2131746590, null));
                            break;
                        } else {
                            fpbVar.setText("");
                            break;
                        }
                    } else {
                        fpbVar.setText(xd6.M0(2131747621, null));
                        break;
                    }
                } else {
                    fpbVar.setText(xd6.M0(2131746357, null));
                    break;
                }
                break;
            case 3:
                vob vobVar = (vob) view;
                String p2 = ls7.p(j2, j, false);
                i3 = ((e) oy8Var).currentAccount;
                SharedPreferences sharedPreferences2 = ef7.s1(i3).X3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? uv6.g("color_", p2, sharedPreferences2, -16776961) : ig3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (vob.f[i9] == g6) {
                            g6 = vob.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                vobVar.b(g6, xd6.M0(2131747622, null), false);
                break;
            case 4:
                w59 w59Var = (w59) view;
                i4 = ((e) oy8Var).currentAccount;
                SharedPreferences sharedPreferences3 = ef7.s1(i4).X3;
                int g7 = uv6.g("popup_", ls7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(ig3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != oy8Var.N) {
                    if (i == oy8Var.O) {
                        w59Var.c(xd6.M0(2131746819, null), g7 == 2, false);
                        w59Var.setTag(2);
                        break;
                    }
                } else {
                    w59Var.c(xd6.M0(2131746818, null), g7 == 1, true);
                    w59Var.setTag(1);
                    break;
                }
                break;
            case 5:
                sec secVar = (sec) view;
                if (ig3.D(j2)) {
                    i6 = ((e) oy8Var).currentAccount;
                    M0 = ef7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) oy8Var).currentAccount;
                    M0 = ef7.s1(i5).M0(Long.valueOf(-j2));
                }
                secVar.a(null, M0);
                break;
            case 6:
                kga kgaVar = (kga) view;
                boolean z = i > 0;
                r11 = i < oy8Var.a0 - 1;
                if (kgaVar.c != z || kgaVar.d != r11) {
                    kgaVar.c = z;
                    kgaVar.d = r11;
                    int i10 = kgaVar.b;
                    if (i10 != 0) {
                        kgaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        kgaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                tob tobVar = (tob) view;
                i7 = ((e) oy8Var).currentAccount;
                SharedPreferences sharedPreferences4 = ef7.s1(i7).X3;
                if (i != oy8Var.F) {
                    if (i != oy8Var.G) {
                        if (i == oy8Var.Q) {
                            String i11 = b00.i("stories_", ls7.p(j2, j, false));
                            if (oy8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            tobVar.f(xd6.M0(2131744393, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = ls7.p(j2, j, false);
                        tobVar.f(xd6.M0(2131748283, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    tobVar.f(xd6.M0(2131747643, null), oy8Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View oh5Var;
        trb trbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                oh5Var = new oh5(context, trbVar);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
            case 1:
                oh5Var = new oqb(0, trbVar, context);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
            case 2:
                oh5Var = new fpb(context, trbVar);
                break;
            case 3:
                oh5Var = new vob(context, trbVar);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
            case 4:
                oh5Var = new w59(context, trbVar);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
            case 5:
                oh5Var = new sec(context, trbVar);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
            case 6:
                oh5Var = new kga(context, (jl9) null);
                break;
            default:
                oh5Var = new tob(context, trbVar);
                vsb.h(xrb.d6, trbVar, oh5Var);
                break;
        }
        return uv6.h(oh5Var, oh5Var, -1, -2);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        int i = ub9Var.f;
        View view = ub9Var.a;
        oy8 oy8Var = this.d;
        if (i == 0) {
            ((oh5) view).a(null, oy8Var.r);
            return;
        }
        if (i == 1) {
            oqb oqbVar = (oqb) view;
            if (ub9Var.b() == oy8Var.Y) {
                oqbVar.a(null, true);
                return;
            } else {
                oqbVar.a(null, oy8Var.r);
                return;
            }
        }
        if (i == 2) {
            ((fpb) view).c(null, oy8Var.r);
            return;
        }
        if (i == 3) {
            ((vob) view).a(null, oy8Var.r);
            return;
        }
        if (i == 4) {
            ((w59) view).b(null, oy8Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        tob tobVar = (tob) view;
        if (ub9Var.b() == oy8Var.G) {
            tobVar.e(null, oy8Var.r);
        } else if (ub9Var.b() == oy8Var.Q) {
            tobVar.e(null, oy8Var.r);
        } else {
            tobVar.e(null, true);
        }
    }
}
