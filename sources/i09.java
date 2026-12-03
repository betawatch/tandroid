// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i09 extends lc9 {
    public final Context c;
    public final /* synthetic */ k09 d;

    public i09(k09 k09Var, Context context) {
        this.d = k09Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        k09 k09Var = this.d;
        if (b == k09Var.G) {
            return k09Var.r;
        }
        if (pd9Var.b() == k09Var.Y) {
            return true;
        }
        switch (pd9Var.f) {
        }
        return k09Var.r;
    }

    @Override // sc9
    public final int b() {
        return this.d.a0;
    }

    @Override // sc9
    public final int d(int i) {
        k09 k09Var = this.d;
        if (i == k09Var.x || i == k09Var.M || i == k09Var.V || i == k09Var.R) {
            return 0;
        }
        if (i == k09Var.H || i == k09Var.I || i == k09Var.K || i == k09Var.J || i == k09Var.S || i == k09Var.T || i == k09Var.Y) {
            return 1;
        }
        if (i == k09Var.P || i == k09Var.X || i == k09Var.L || i == k09Var.U) {
            return 2;
        }
        if (i == k09Var.W) {
            return 3;
        }
        if (i == k09Var.N || i == k09Var.O) {
            return 4;
        }
        if (i == k09Var.y) {
            return 5;
        }
        if (i == k09Var.E || i == k09Var.Z) {
            return 6;
        }
        return (i == k09Var.F || i == k09Var.G || i == k09Var.Q) ? 7 : 0;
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
        k09 k09Var = this.d;
        stb stbVar = k09Var.e;
        long j = k09Var.h;
        long j2 = k09Var.f;
        int i8 = pd9Var.f;
        View view = pd9Var.a;
        switch (i8) {
            case 0:
                hj5 hj5Var = (hj5) view;
                if (i != k09Var.x) {
                    if (i != k09Var.M) {
                        if (i != k09Var.V) {
                            if (i == k09Var.R) {
                                hj5Var.setText(qf6.M0(2131742915, null));
                                break;
                            }
                        } else {
                            hj5Var.setText(qf6.M0(2131747618, null));
                            break;
                        }
                    } else {
                        hj5Var.setText(qf6.M0(2131746353, null));
                        break;
                    }
                } else {
                    hj5Var.setText(qf6.M0(2131750427, null));
                    break;
                }
                break;
            case 1:
                osb osbVar = (osb) view;
                String p = fu7.p(j2, j, false);
                i2 = ((e) k09Var).currentAccount;
                SharedPreferences sharedPreferences = ah7.s1(i2).Z3;
                if (i != k09Var.Y) {
                    uub.X(osbVar.getTextView(), wtb.G6, stbVar);
                    if (i != k09Var.H) {
                        if (i != k09Var.S) {
                            if (i != k09Var.I) {
                                if (i != k09Var.K) {
                                    if (i != k09Var.J) {
                                        if (i == k09Var.T) {
                                            int g = x07.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            osbVar.c(qf6.M0(2131743253, null), qf6.M0(2131748466, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        osbVar.c(qf6.M0(2131743253, null), qf6.M0(2131743251, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    osbVar.c(qf6.M0(2131743253, null), qf6.M0(2131745079, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                osbVar.c(qf6.M0(2131743253, null), qf6.M0(2131743252, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = x07.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = x07.g("smart_delay_", p, sharedPreferences, es7.J2);
                                        if (g2 != 0) {
                                            osbVar.c(qf6.M0(2131745013, null), qf6.a0("SmartNotificationsInfo", null, 2131745011, Integer.valueOf(g2), qf6.G(g3 / 60, "Minutes", new Object[0])), false, k09Var.K != -1);
                                            break;
                                        } else {
                                            osbVar.c(qf6.M0(2131745013, null), qf6.M0(2131745012, null), false, k09Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = x07.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        osbVar.c(qf6.M0(2131747620, null), qf6.M0(2131747595, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    osbVar.c(qf6.M0(2131747620, null), qf6.M0(2131747596, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                osbVar.c(qf6.M0(2131747620, null), qf6.M0(2131747594, null), false, false);
                                                break;
                                            }
                                        } else {
                                            osbVar.c(qf6.M0(2131747620, null), qf6.M0(2131747593, null), false, false);
                                            break;
                                        }
                                    } else {
                                        osbVar.c(qf6.M0(2131747620, null), qf6.M0(2131747597, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = x07.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = qf6.M0(2131743253, null);
                                                String M03 = qf6.M0(2131748466, null);
                                                if (k09Var.J == -1 && k09Var.K == -1) {
                                                    r11 = false;
                                                }
                                                osbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = qf6.M0(2131743253, null);
                                            String M05 = qf6.M0(2131743251, null);
                                            if (k09Var.J == -1 && k09Var.K == -1) {
                                                r11 = false;
                                            }
                                            osbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = qf6.M0(2131743253, null);
                                        String M07 = qf6.M0(2131745079, null);
                                        if (k09Var.J == -1 && k09Var.K == -1) {
                                            r11 = false;
                                        }
                                        osbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = qf6.M0(2131743253, null);
                                    String M09 = qf6.M0(2131743252, null);
                                    if (k09Var.J == -1 && k09Var.K == -1) {
                                        r11 = false;
                                    }
                                    osbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(a10.i("ringtone_", p), qf6.M0(2131751556, null));
                            if (string.equals("NoSound")) {
                                string = qf6.M0(2131747869, null);
                            }
                            osbVar.c(qf6.M0(2131742877, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(a10.i("sound_", p), qf6.M0(2131744993, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = k09Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? qf6.M0(2131751636, null) : yu7.g0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = qf6.M0(2131747869, null);
                        } else if (string2.equals("Default")) {
                            string2 = qf6.M0(2131744993, null);
                        }
                        osbVar.c(qf6.M0(2131744996, null), string2, false, true);
                        break;
                    }
                } else {
                    osbVar.b(qf6.M0(2131745816, null), false);
                    uub.X(osbVar.getTextView(), wtb.q7, stbVar);
                    break;
                }
                break;
            case 2:
                grb grbVar = (grb) view;
                grbVar.setFixedSize(0);
                if (i != k09Var.P) {
                    if (i != k09Var.X) {
                        if (i != k09Var.L) {
                            if (i == k09Var.U) {
                                grbVar.setText(qf6.M0(2131742880, null));
                                break;
                            }
                        } else if (k09Var.K != -1) {
                            grbVar.setText(qf6.M0(2131746585, null));
                            break;
                        } else {
                            grbVar.setText("");
                            break;
                        }
                    } else {
                        grbVar.setText(qf6.M0(2131747616, null));
                        break;
                    }
                } else {
                    grbVar.setText(qf6.M0(2131746352, null));
                    break;
                }
                break;
            case 3:
                wqb wqbVar = (wqb) view;
                String p2 = fu7.p(j2, j, false);
                i3 = ((e) k09Var).currentAccount;
                SharedPreferences sharedPreferences2 = ah7.s1(i3).Z3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? x07.g("color_", p2, sharedPreferences2, -16776961) : vh3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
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
                wqbVar.b(g6, qf6.M0(2131747617, null), false);
                break;
            case 4:
                s79 s79Var = (s79) view;
                i4 = ((e) k09Var).currentAccount;
                SharedPreferences sharedPreferences3 = ah7.s1(i4).Z3;
                int g7 = x07.g("popup_", fu7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(vh3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != k09Var.N) {
                    if (i == k09Var.O) {
                        s79Var.c(qf6.M0(2131746814, null), g7 == 2, false);
                        s79Var.setTag(2);
                        break;
                    }
                } else {
                    s79Var.c(qf6.M0(2131746813, null), g7 == 1, true);
                    s79Var.setTag(1);
                    break;
                }
                break;
            case 5:
                ugc ugcVar = (ugc) view;
                if (vh3.D(j2)) {
                    i6 = ((e) k09Var).currentAccount;
                    M0 = ah7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) k09Var).currentAccount;
                    M0 = ah7.s1(i5).M0(Long.valueOf(-j2));
                }
                ugcVar.a(null, M0);
                break;
            case 6:
                fia fiaVar = (fia) view;
                boolean z = i > 0;
                r11 = i < k09Var.a0 - 1;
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
                i7 = ((e) k09Var).currentAccount;
                SharedPreferences sharedPreferences4 = ah7.s1(i7).Z3;
                if (i != k09Var.F) {
                    if (i != k09Var.G) {
                        if (i == k09Var.Q) {
                            String i11 = a10.i("stories_", fu7.p(j2, j, false));
                            if (k09Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            uqbVar.f(qf6.M0(2131744385, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = fu7.p(j2, j, false);
                        uqbVar.f(qf6.M0(2131748280, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    uqbVar.f(qf6.M0(2131747638, null), k09Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View hj5Var;
        stb stbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                hj5Var = new hj5(context, stbVar);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
            case 1:
                hj5Var = new osb(0, stbVar, context);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
            case 2:
                hj5Var = new grb(context, stbVar);
                break;
            case 3:
                hj5Var = new wqb(context, stbVar);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
            case 4:
                hj5Var = new s79(context, stbVar);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
            case 5:
                hj5Var = new ugc(context, stbVar);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
            case 6:
                hj5Var = new fia(context, (ep9) null);
                break;
            default:
                hj5Var = new uqb(context, stbVar);
                uub.h(wtb.d6, stbVar, hj5Var);
                break;
        }
        return x07.h(hj5Var, hj5Var, -1, -2);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int i = pd9Var.f;
        View view = pd9Var.a;
        k09 k09Var = this.d;
        if (i == 0) {
            ((hj5) view).a(null, k09Var.r);
            return;
        }
        if (i == 1) {
            osb osbVar = (osb) view;
            if (pd9Var.b() == k09Var.Y) {
                osbVar.a(null, true);
                return;
            } else {
                osbVar.a(null, k09Var.r);
                return;
            }
        }
        if (i == 2) {
            ((grb) view).c(null, k09Var.r);
            return;
        }
        if (i == 3) {
            ((wqb) view).a(null, k09Var.r);
            return;
        }
        if (i == 4) {
            ((s79) view).b(null, k09Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        uqb uqbVar = (uqb) view;
        if (pd9Var.b() == k09Var.G) {
            uqbVar.e(null, k09Var.r);
        } else if (pd9Var.b() == k09Var.Q) {
            uqbVar.e(null, k09Var.r);
        } else {
            uqbVar.e(null, true);
        }
    }
}
