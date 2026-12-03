// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class h09 extends lc9 {
    public final Context c;
    public final /* synthetic */ j09 d;

    public h09(j09 j09Var, Context context) {
        this.d = j09Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        j09 j09Var = this.d;
        if (b == j09Var.G) {
            return j09Var.r;
        }
        if (pd9Var.b() == j09Var.Y) {
            return true;
        }
        switch (pd9Var.f) {
        }
        return j09Var.r;
    }

    @Override // sc9
    public final int b() {
        return this.d.a0;
    }

    @Override // sc9
    public final int d(int i) {
        j09 j09Var = this.d;
        if (i == j09Var.x || i == j09Var.M || i == j09Var.V || i == j09Var.R) {
            return 0;
        }
        if (i == j09Var.H || i == j09Var.I || i == j09Var.K || i == j09Var.J || i == j09Var.S || i == j09Var.T || i == j09Var.Y) {
            return 1;
        }
        if (i == j09Var.P || i == j09Var.X || i == j09Var.L || i == j09Var.U) {
            return 2;
        }
        if (i == j09Var.W) {
            return 3;
        }
        if (i == j09Var.N || i == j09Var.O) {
            return 4;
        }
        if (i == j09Var.y) {
            return 5;
        }
        if (i == j09Var.E || i == j09Var.Z) {
            return 6;
        }
        return (i == j09Var.F || i == j09Var.G || i == j09Var.Q) ? 7 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        j09 j09Var = this.d;
        stb stbVar = j09Var.e;
        long j = j09Var.h;
        long j2 = j09Var.f;
        int i8 = pd9Var.f;
        View view = pd9Var.a;
        switch (i8) {
            case 0:
                gj5 gj5Var = (gj5) view;
                if (i != j09Var.x) {
                    if (i != j09Var.M) {
                        if (i != j09Var.V) {
                            if (i == j09Var.R) {
                                gj5Var.setText(pf6.M0(2131742917, null));
                                break;
                            }
                        } else {
                            gj5Var.setText(pf6.M0(2131747618, null));
                            break;
                        }
                    } else {
                        gj5Var.setText(pf6.M0(2131746353, null));
                        break;
                    }
                } else {
                    gj5Var.setText(pf6.M0(2131750427, null));
                    break;
                }
                break;
            case 1:
                osb osbVar = (osb) view;
                String p = fu7.p(j2, j, false);
                i2 = ((e) j09Var).currentAccount;
                SharedPreferences sharedPreferences = zg7.s1(i2).X3;
                if (i != j09Var.Y) {
                    vub.X(osbVar.getTextView(), xtb.G6, stbVar);
                    if (i != j09Var.H) {
                        if (i != j09Var.S) {
                            if (i != j09Var.I) {
                                if (i != j09Var.K) {
                                    if (i != j09Var.J) {
                                        if (i == j09Var.T) {
                                            int g = ny6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            osbVar.c(pf6.M0(2131743255, null), pf6.M0(2131748466, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        osbVar.c(pf6.M0(2131743255, null), pf6.M0(2131743253, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    osbVar.c(pf6.M0(2131743255, null), pf6.M0(2131745081, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                osbVar.c(pf6.M0(2131743255, null), pf6.M0(2131743254, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = ny6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = ny6.g("smart_delay_", p, sharedPreferences, es7.J2);
                                        if (g2 != 0) {
                                            osbVar.c(pf6.M0(2131745015, null), pf6.a0("SmartNotificationsInfo", null, 2131745013, Integer.valueOf(g2), pf6.G(g3 / 60, "Minutes", new Object[0])), false, j09Var.K != -1);
                                            break;
                                        } else {
                                            osbVar.c(pf6.M0(2131745015, null), pf6.M0(2131745014, null), false, j09Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = ny6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        osbVar.c(pf6.M0(2131747620, null), pf6.M0(2131747595, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    osbVar.c(pf6.M0(2131747620, null), pf6.M0(2131747596, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                osbVar.c(pf6.M0(2131747620, null), pf6.M0(2131747594, null), false, false);
                                                break;
                                            }
                                        } else {
                                            osbVar.c(pf6.M0(2131747620, null), pf6.M0(2131747593, null), false, false);
                                            break;
                                        }
                                    } else {
                                        osbVar.c(pf6.M0(2131747620, null), pf6.M0(2131747597, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = ny6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = pf6.M0(2131743255, null);
                                                String M03 = pf6.M0(2131748466, null);
                                                if (j09Var.J == -1 && j09Var.K == -1) {
                                                    r11 = false;
                                                }
                                                osbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = pf6.M0(2131743255, null);
                                            String M05 = pf6.M0(2131743253, null);
                                            if (j09Var.J == -1 && j09Var.K == -1) {
                                                r11 = false;
                                            }
                                            osbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = pf6.M0(2131743255, null);
                                        String M07 = pf6.M0(2131745081, null);
                                        if (j09Var.J == -1 && j09Var.K == -1) {
                                            r11 = false;
                                        }
                                        osbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = pf6.M0(2131743255, null);
                                    String M09 = pf6.M0(2131743254, null);
                                    if (j09Var.J == -1 && j09Var.K == -1) {
                                        r11 = false;
                                    }
                                    osbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(z00.i("ringtone_", p), pf6.M0(2131751556, null));
                            if (string.equals("NoSound")) {
                                string = pf6.M0(2131747869, null);
                            }
                            osbVar.c(pf6.M0(2131742879, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(z00.i("sound_", p), pf6.M0(2131744995, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = j09Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? pf6.M0(2131751636, null) : yu7.g0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = pf6.M0(2131747869, null);
                        } else if (string2.equals("Default")) {
                            string2 = pf6.M0(2131744995, null);
                        }
                        osbVar.c(pf6.M0(2131744998, null), string2, false, true);
                        break;
                    }
                } else {
                    osbVar.b(pf6.M0(2131745818, null), false);
                    vub.X(osbVar.getTextView(), xtb.q7, stbVar);
                    break;
                }
                break;
            case 2:
                grb grbVar = (grb) view;
                grbVar.setFixedSize(0);
                if (i != j09Var.P) {
                    if (i != j09Var.X) {
                        if (i != j09Var.L) {
                            if (i == j09Var.U) {
                                grbVar.setText(pf6.M0(2131742882, null));
                                break;
                            }
                        } else if (j09Var.K != -1) {
                            grbVar.setText(pf6.M0(2131746585, null));
                            break;
                        } else {
                            grbVar.setText("");
                            break;
                        }
                    } else {
                        grbVar.setText(pf6.M0(2131747616, null));
                        break;
                    }
                } else {
                    grbVar.setText(pf6.M0(2131746352, null));
                    break;
                }
                break;
            case 3:
                wqb wqbVar = (wqb) view;
                String p2 = fu7.p(j2, j, false);
                i3 = ((e) j09Var).currentAccount;
                SharedPreferences sharedPreferences2 = zg7.s1(i3).X3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? ny6.g("color_", p2, sharedPreferences2, -16776961) : uh3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (wqb.f[i9] == g6) {
                            g6 = wqb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                wqbVar.b(g6, pf6.M0(2131747617, null), false);
                break;
            case 4:
                s79 s79Var = (s79) view;
                i4 = ((e) j09Var).currentAccount;
                SharedPreferences sharedPreferences3 = zg7.s1(i4).X3;
                int g7 = ny6.g("popup_", fu7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(uh3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != j09Var.N) {
                    if (i == j09Var.O) {
                        s79Var.c(pf6.M0(2131746814, null), g7 == 2, false);
                        s79Var.setTag(2);
                        break;
                    }
                } else {
                    s79Var.c(pf6.M0(2131746813, null), g7 == 1, true);
                    s79Var.setTag(1);
                    break;
                }
                break;
            case 5:
                ugc ugcVar = (ugc) view;
                if (uh3.D(j2)) {
                    i6 = ((e) j09Var).currentAccount;
                    M0 = zg7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) j09Var).currentAccount;
                    M0 = zg7.s1(i5).M0(Long.valueOf(-j2));
                }
                ugcVar.a(null, M0);
                break;
            case 6:
                fia fiaVar = (fia) view;
                boolean z = i > 0;
                r11 = i < j09Var.a0 - 1;
                if (fiaVar.c != z || fiaVar.d != r11) {
                    fiaVar.c = z;
                    fiaVar.d = r11;
                    int i10 = fiaVar.b;
                    if (i10 != 0) {
                        fiaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        fiaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                uqb uqbVar = (uqb) view;
                i7 = ((e) j09Var).currentAccount;
                SharedPreferences sharedPreferences4 = zg7.s1(i7).X3;
                if (i != j09Var.F) {
                    if (i != j09Var.G) {
                        if (i == j09Var.Q) {
                            String i11 = z00.i("stories_", fu7.p(j2, j, false));
                            if (j09Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            uqbVar.f(pf6.M0(2131744387, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = fu7.p(j2, j, false);
                        uqbVar.f(pf6.M0(2131748280, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    uqbVar.f(pf6.M0(2131747638, null), j09Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View gj5Var;
        stb stbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                gj5Var = new gj5(context, stbVar);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
            case 1:
                gj5Var = new osb(0, stbVar, context);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
            case 2:
                gj5Var = new grb(context, stbVar);
                break;
            case 3:
                gj5Var = new wqb(context, stbVar);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
            case 4:
                gj5Var = new s79(context, stbVar);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
            case 5:
                gj5Var = new ugc(context, stbVar);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
            case 6:
                gj5Var = new fia(context, (dn9) null);
                break;
            default:
                gj5Var = new uqb(context, stbVar);
                vub.h(xtb.d6, stbVar, gj5Var);
                break;
        }
        return ny6.h(gj5Var, gj5Var, -1, -2);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int i = pd9Var.f;
        View view = pd9Var.a;
        j09 j09Var = this.d;
        if (i == 0) {
            ((gj5) view).a(null, j09Var.r);
            return;
        }
        if (i == 1) {
            osb osbVar = (osb) view;
            if (pd9Var.b() == j09Var.Y) {
                osbVar.a(null, true);
                return;
            } else {
                osbVar.a(null, j09Var.r);
                return;
            }
        }
        if (i == 2) {
            ((grb) view).c(null, j09Var.r);
            return;
        }
        if (i == 3) {
            ((wqb) view).a(null, j09Var.r);
            return;
        }
        if (i == 4) {
            ((s79) view).b(null, j09Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        uqb uqbVar = (uqb) view;
        if (pd9Var.b() == j09Var.G) {
            uqbVar.e(null, j09Var.r);
        } else if (pd9Var.b() == j09Var.Q) {
            uqbVar.e(null, j09Var.r);
        } else {
            uqbVar.e(null, true);
        }
    }
}
