// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pz8 extends sb9 {
    public final Context c;
    public final /* synthetic */ rz8 d;

    public pz8(rz8 rz8Var, Context context) {
        this.d = rz8Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int b = yc9Var.b();
        rz8 rz8Var = this.d;
        if (b == rz8Var.G) {
            return rz8Var.r;
        }
        if (yc9Var.b() == rz8Var.Y) {
            return true;
        }
        switch (yc9Var.f) {
        }
        return rz8Var.r;
    }

    @Override // bc9
    public final int b() {
        return this.d.a0;
    }

    @Override // bc9
    public final int d(int i) {
        rz8 rz8Var = this.d;
        if (i == rz8Var.x || i == rz8Var.M || i == rz8Var.V || i == rz8Var.R) {
            return 0;
        }
        if (i == rz8Var.H || i == rz8Var.I || i == rz8Var.K || i == rz8Var.J || i == rz8Var.S || i == rz8Var.T || i == rz8Var.Y) {
            return 1;
        }
        if (i == rz8Var.P || i == rz8Var.X || i == rz8Var.L || i == rz8Var.U) {
            return 2;
        }
        if (i == rz8Var.W) {
            return 3;
        }
        if (i == rz8Var.N || i == rz8Var.O) {
            return 4;
        }
        if (i == rz8Var.y) {
            return 5;
        }
        if (i == rz8Var.E || i == rz8Var.Z) {
            return 6;
        }
        return (i == rz8Var.F || i == rz8Var.G || i == rz8Var.Q) ? 7 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        rz8 rz8Var = this.d;
        ysb ysbVar = rz8Var.e;
        long j = rz8Var.h;
        long j2 = rz8Var.f;
        int i8 = yc9Var.f;
        View view = yc9Var.a;
        switch (i8) {
            case 0:
                mi5 mi5Var = (mi5) view;
                if (i != rz8Var.x) {
                    if (i != rz8Var.M) {
                        if (i != rz8Var.V) {
                            if (i == rz8Var.R) {
                                mi5Var.setText(ve6.M0(2131742923, null));
                                break;
                            }
                        } else {
                            mi5Var.setText(ve6.M0(2131747623, null));
                            break;
                        }
                    } else {
                        mi5Var.setText(ve6.M0(2131746358, null));
                        break;
                    }
                } else {
                    mi5Var.setText(ve6.M0(2131750427, null));
                    break;
                }
                break;
            case 1:
                trb trbVar = (trb) view;
                String p = ot7.p(j2, j, false);
                i2 = ((e) rz8Var).currentAccount;
                SharedPreferences sharedPreferences = fg7.s1(i2).X3;
                if (i != rz8Var.Y) {
                    aub.X(trbVar.getTextView(), ctb.G6, ysbVar);
                    if (i != rz8Var.H) {
                        if (i != rz8Var.S) {
                            if (i != rz8Var.I) {
                                if (i != rz8Var.K) {
                                    if (i != rz8Var.J) {
                                        if (i == rz8Var.T) {
                                            int g = sw6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            trbVar.c(ve6.M0(2131743261, null), ve6.M0(2131748469, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        trbVar.c(ve6.M0(2131743261, null), ve6.M0(2131743259, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    trbVar.c(ve6.M0(2131743261, null), ve6.M0(2131745086, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                trbVar.c(ve6.M0(2131743261, null), ve6.M0(2131743260, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = sw6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = sw6.g("smart_delay_", p, sharedPreferences, nr7.J2);
                                        if (g2 != 0) {
                                            trbVar.c(ve6.M0(2131745020, null), ve6.a0("SmartNotificationsInfo", null, 2131745018, Integer.valueOf(g2), ve6.G(g3 / 60, "Minutes", new Object[0])), false, rz8Var.K != -1);
                                            break;
                                        } else {
                                            trbVar.c(ve6.M0(2131745020, null), ve6.M0(2131745019, null), false, rz8Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = sw6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        trbVar.c(ve6.M0(2131747625, null), ve6.M0(2131747600, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    trbVar.c(ve6.M0(2131747625, null), ve6.M0(2131747601, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                trbVar.c(ve6.M0(2131747625, null), ve6.M0(2131747599, null), false, false);
                                                break;
                                            }
                                        } else {
                                            trbVar.c(ve6.M0(2131747625, null), ve6.M0(2131747598, null), false, false);
                                            break;
                                        }
                                    } else {
                                        trbVar.c(ve6.M0(2131747625, null), ve6.M0(2131747602, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = sw6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = ve6.M0(2131743261, null);
                                                String M03 = ve6.M0(2131748469, null);
                                                if (rz8Var.J == -1 && rz8Var.K == -1) {
                                                    r11 = false;
                                                }
                                                trbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = ve6.M0(2131743261, null);
                                            String M05 = ve6.M0(2131743259, null);
                                            if (rz8Var.J == -1 && rz8Var.K == -1) {
                                                r11 = false;
                                            }
                                            trbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = ve6.M0(2131743261, null);
                                        String M07 = ve6.M0(2131745086, null);
                                        if (rz8Var.J == -1 && rz8Var.K == -1) {
                                            r11 = false;
                                        }
                                        trbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = ve6.M0(2131743261, null);
                                    String M09 = ve6.M0(2131743260, null);
                                    if (rz8Var.J == -1 && rz8Var.K == -1) {
                                        r11 = false;
                                    }
                                    trbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(m00.i("ringtone_", p), ve6.M0(2131751556, null));
                            if (string.equals("NoSound")) {
                                string = ve6.M0(2131747874, null);
                            }
                            trbVar.c(ve6.M0(2131742885, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(m00.i("sound_", p), ve6.M0(2131745000, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = rz8Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? ve6.M0(2131751636, null) : hu7.f0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = ve6.M0(2131747874, null);
                        } else if (string2.equals("Default")) {
                            string2 = ve6.M0(2131745000, null);
                        }
                        trbVar.c(ve6.M0(2131745003, null), string2, false, true);
                        break;
                    }
                } else {
                    trbVar.b(ve6.M0(2131745823, null), false);
                    aub.X(trbVar.getTextView(), ctb.q7, ysbVar);
                    break;
                }
                break;
            case 2:
                lqb lqbVar = (lqb) view;
                lqbVar.setFixedSize(0);
                if (i != rz8Var.P) {
                    if (i != rz8Var.X) {
                        if (i != rz8Var.L) {
                            if (i == rz8Var.U) {
                                lqbVar.setText(ve6.M0(2131742888, null));
                                break;
                            }
                        } else if (rz8Var.K != -1) {
                            lqbVar.setText(ve6.M0(2131746590, null));
                            break;
                        } else {
                            lqbVar.setText("");
                            break;
                        }
                    } else {
                        lqbVar.setText(ve6.M0(2131747621, null));
                        break;
                    }
                } else {
                    lqbVar.setText(ve6.M0(2131746357, null));
                    break;
                }
                break;
            case 3:
                bqb bqbVar = (bqb) view;
                String p2 = ot7.p(j2, j, false);
                i3 = ((e) rz8Var).currentAccount;
                SharedPreferences sharedPreferences2 = fg7.s1(i3).X3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? sw6.g("color_", p2, sharedPreferences2, -16776961) : bh3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (bqb.f[i9] == g6) {
                            g6 = bqb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                bqbVar.b(g6, ve6.M0(2131747622, null), false);
                break;
            case 4:
                y69 y69Var = (y69) view;
                i4 = ((e) rz8Var).currentAccount;
                SharedPreferences sharedPreferences3 = fg7.s1(i4).X3;
                int g7 = sw6.g("popup_", ot7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(bh3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != rz8Var.N) {
                    if (i == rz8Var.O) {
                        y69Var.c(ve6.M0(2131746819, null), g7 == 2, false);
                        y69Var.setTag(2);
                        break;
                    }
                } else {
                    y69Var.c(ve6.M0(2131746818, null), g7 == 1, true);
                    y69Var.setTag(1);
                    break;
                }
                break;
            case 5:
                xfc xfcVar = (xfc) view;
                if (bh3.D(j2)) {
                    i6 = ((e) rz8Var).currentAccount;
                    M0 = fg7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) rz8Var).currentAccount;
                    M0 = fg7.s1(i5).M0(Long.valueOf(-j2));
                }
                xfcVar.a(null, M0);
                break;
            case 6:
                oha ohaVar = (oha) view;
                boolean z = i > 0;
                r11 = i < rz8Var.a0 - 1;
                if (ohaVar.c != z || ohaVar.d != r11) {
                    ohaVar.c = z;
                    ohaVar.d = r11;
                    int i10 = ohaVar.b;
                    if (i10 != 0) {
                        ohaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        ohaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                zpb zpbVar = (zpb) view;
                i7 = ((e) rz8Var).currentAccount;
                SharedPreferences sharedPreferences4 = fg7.s1(i7).X3;
                if (i != rz8Var.F) {
                    if (i != rz8Var.G) {
                        if (i == rz8Var.Q) {
                            String i11 = m00.i("stories_", ot7.p(j2, j, false));
                            if (rz8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            zpbVar.f(ve6.M0(2131744393, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = ot7.p(j2, j, false);
                        zpbVar.f(ve6.M0(2131748283, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    zpbVar.f(ve6.M0(2131747643, null), rz8Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View mi5Var;
        ysb ysbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                mi5Var = new mi5(context, ysbVar);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
            case 1:
                mi5Var = new trb(0, ysbVar, context);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
            case 2:
                mi5Var = new lqb(context, ysbVar);
                break;
            case 3:
                mi5Var = new bqb(context, ysbVar);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
            case 4:
                mi5Var = new y69(context, ysbVar);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
            case 5:
                mi5Var = new xfc(context, ysbVar);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
            case 6:
                mi5Var = new oha(context, (mm9) null);
                break;
            default:
                mi5Var = new zpb(context, ysbVar);
                aub.h(ctb.d6, ysbVar, mi5Var);
                break;
        }
        return sw6.h(mi5Var, mi5Var, -1, -2);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        int i = yc9Var.f;
        View view = yc9Var.a;
        rz8 rz8Var = this.d;
        if (i == 0) {
            ((mi5) view).a(null, rz8Var.r);
            return;
        }
        if (i == 1) {
            trb trbVar = (trb) view;
            if (yc9Var.b() == rz8Var.Y) {
                trbVar.a(null, true);
                return;
            } else {
                trbVar.a(null, rz8Var.r);
                return;
            }
        }
        if (i == 2) {
            ((lqb) view).c(null, rz8Var.r);
            return;
        }
        if (i == 3) {
            ((bqb) view).a(null, rz8Var.r);
            return;
        }
        if (i == 4) {
            ((y69) view).b(null, rz8Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        zpb zpbVar = (zpb) view;
        if (yc9Var.b() == rz8Var.G) {
            zpbVar.e(null, rz8Var.r);
        } else if (yc9Var.b() == rz8Var.Q) {
            zpbVar.e(null, rz8Var.r);
        } else {
            zpbVar.e(null, true);
        }
    }
}
