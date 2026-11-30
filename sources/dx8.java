// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dx8 extends k99 {
    public final Context c;
    public final /* synthetic */ fx8 d;

    public dx8(fx8 fx8Var, Context context) {
        this.d = fx8Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int b = na9Var.b();
        fx8 fx8Var = this.d;
        if (b == fx8Var.G) {
            return fx8Var.r;
        }
        if (na9Var.b() == fx8Var.Y) {
            return true;
        }
        switch (na9Var.f) {
        }
        return fx8Var.r;
    }

    @Override // r99
    public final int b() {
        return this.d.a0;
    }

    @Override // r99
    public final int d(int i) {
        fx8 fx8Var = this.d;
        if (i == fx8Var.x || i == fx8Var.M || i == fx8Var.V || i == fx8Var.R) {
            return 0;
        }
        if (i == fx8Var.H || i == fx8Var.I || i == fx8Var.K || i == fx8Var.J || i == fx8Var.S || i == fx8Var.T || i == fx8Var.Y) {
            return 1;
        }
        if (i == fx8Var.P || i == fx8Var.X || i == fx8Var.L || i == fx8Var.U) {
            return 2;
        }
        if (i == fx8Var.W) {
            return 3;
        }
        if (i == fx8Var.N || i == fx8Var.O) {
            return 4;
        }
        if (i == fx8Var.y) {
            return 5;
        }
        if (i == fx8Var.E || i == fx8Var.Z) {
            return 6;
        }
        return (i == fx8Var.F || i == fx8Var.G || i == fx8Var.Q) ? 7 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        fx8 fx8Var = this.d;
        kqb kqbVar = fx8Var.e;
        long j = fx8Var.h;
        long j2 = fx8Var.f;
        int i8 = na9Var.f;
        View view = na9Var.a;
        switch (i8) {
            case 0:
                kg5 kg5Var = (kg5) view;
                if (i != fx8Var.x) {
                    if (i != fx8Var.M) {
                        if (i != fx8Var.V) {
                            if (i == fx8Var.R) {
                                kg5Var.setText(sc6.M0(2131742923, null));
                                break;
                            }
                        } else {
                            kg5Var.setText(sc6.M0(2131747623, null));
                            break;
                        }
                    } else {
                        kg5Var.setText(sc6.M0(2131746358, null));
                        break;
                    }
                } else {
                    kg5Var.setText(sc6.M0(2131750427, null));
                    break;
                }
                break;
            case 1:
                gpb gpbVar = (gpb) view;
                String p = dr7.p(j2, j, false);
                i2 = ((e) fx8Var).currentAccount;
                SharedPreferences sharedPreferences = ce7.s1(i2).X3;
                if (i != fx8Var.Y) {
                    nrb.X(gpbVar.getTextView(), pqb.G6, kqbVar);
                    if (i != fx8Var.H) {
                        if (i != fx8Var.S) {
                            if (i != fx8Var.I) {
                                if (i != fx8Var.K) {
                                    if (i != fx8Var.J) {
                                        if (i == fx8Var.T) {
                                            int g = uv6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            gpbVar.c(sc6.M0(2131743261, null), sc6.M0(2131748469, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        gpbVar.c(sc6.M0(2131743261, null), sc6.M0(2131743259, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    gpbVar.c(sc6.M0(2131743261, null), sc6.M0(2131745086, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                gpbVar.c(sc6.M0(2131743261, null), sc6.M0(2131743260, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = uv6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = uv6.g("smart_delay_", p, sharedPreferences, ep7.J2);
                                        if (g2 != 0) {
                                            gpbVar.c(sc6.M0(2131745020, null), sc6.a0("SmartNotificationsInfo", null, 2131745018, Integer.valueOf(g2), sc6.G(g3 / 60, "Minutes", new Object[0])), false, fx8Var.K != -1);
                                            break;
                                        } else {
                                            gpbVar.c(sc6.M0(2131745020, null), sc6.M0(2131745019, null), false, fx8Var.K != -1);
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
                                                        gpbVar.c(sc6.M0(2131747625, null), sc6.M0(2131747600, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    gpbVar.c(sc6.M0(2131747625, null), sc6.M0(2131747601, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                gpbVar.c(sc6.M0(2131747625, null), sc6.M0(2131747599, null), false, false);
                                                break;
                                            }
                                        } else {
                                            gpbVar.c(sc6.M0(2131747625, null), sc6.M0(2131747598, null), false, false);
                                            break;
                                        }
                                    } else {
                                        gpbVar.c(sc6.M0(2131747625, null), sc6.M0(2131747602, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = uv6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = sc6.M0(2131743261, null);
                                                String M03 = sc6.M0(2131748469, null);
                                                if (fx8Var.J == -1 && fx8Var.K == -1) {
                                                    r11 = false;
                                                }
                                                gpbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = sc6.M0(2131743261, null);
                                            String M05 = sc6.M0(2131743259, null);
                                            if (fx8Var.J == -1 && fx8Var.K == -1) {
                                                r11 = false;
                                            }
                                            gpbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = sc6.M0(2131743261, null);
                                        String M07 = sc6.M0(2131745086, null);
                                        if (fx8Var.J == -1 && fx8Var.K == -1) {
                                            r11 = false;
                                        }
                                        gpbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = sc6.M0(2131743261, null);
                                    String M09 = sc6.M0(2131743260, null);
                                    if (fx8Var.J == -1 && fx8Var.K == -1) {
                                        r11 = false;
                                    }
                                    gpbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(b00.i("ringtone_", p), sc6.M0(2131751556, null));
                            if (string.equals("NoSound")) {
                                string = sc6.M0(2131747874, null);
                            }
                            gpbVar.c(sc6.M0(2131742885, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(b00.i("sound_", p), sc6.M0(2131745000, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = fx8Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? sc6.M0(2131751636, null) : vr7.e0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = sc6.M0(2131747874, null);
                        } else if (string2.equals("Default")) {
                            string2 = sc6.M0(2131745000, null);
                        }
                        gpbVar.c(sc6.M0(2131745003, null), string2, false, true);
                        break;
                    }
                } else {
                    gpbVar.b(sc6.M0(2131745823, null), false);
                    nrb.X(gpbVar.getTextView(), pqb.q7, kqbVar);
                    break;
                }
                break;
            case 2:
                xnb xnbVar = (xnb) view;
                xnbVar.setFixedSize(0);
                if (i != fx8Var.P) {
                    if (i != fx8Var.X) {
                        if (i != fx8Var.L) {
                            if (i == fx8Var.U) {
                                xnbVar.setText(sc6.M0(2131742888, null));
                                break;
                            }
                        } else if (fx8Var.K != -1) {
                            xnbVar.setText(sc6.M0(2131746590, null));
                            break;
                        } else {
                            xnbVar.setText("");
                            break;
                        }
                    } else {
                        xnbVar.setText(sc6.M0(2131747621, null));
                        break;
                    }
                } else {
                    xnbVar.setText(sc6.M0(2131746357, null));
                    break;
                }
                break;
            case 3:
                nnb nnbVar = (nnb) view;
                String p2 = dr7.p(j2, j, false);
                i3 = ((e) fx8Var).currentAccount;
                SharedPreferences sharedPreferences2 = ce7.s1(i3).X3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? uv6.g("color_", p2, sharedPreferences2, -16776961) : fg3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (nnb.f[i9] == g6) {
                            g6 = nnb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                nnbVar.b(g6, sc6.M0(2131747622, null), false);
                break;
            case 4:
                q49 q49Var = (q49) view;
                i4 = ((e) fx8Var).currentAccount;
                SharedPreferences sharedPreferences3 = ce7.s1(i4).X3;
                int g7 = uv6.g("popup_", dr7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(fg3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != fx8Var.N) {
                    if (i == fx8Var.O) {
                        q49Var.c(sc6.M0(2131746819, null), g7 == 2, false);
                        q49Var.setTag(2);
                        break;
                    }
                } else {
                    q49Var.c(sc6.M0(2131746818, null), g7 == 1, true);
                    q49Var.setTag(1);
                    break;
                }
                break;
            case 5:
                ldc ldcVar = (ldc) view;
                if (fg3.D(j2)) {
                    i6 = ((e) fx8Var).currentAccount;
                    M0 = ce7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) fx8Var).currentAccount;
                    M0 = ce7.s1(i5).M0(Long.valueOf(-j2));
                }
                ldcVar.a(null, M0);
                break;
            case 6:
                efa efaVar = (efa) view;
                boolean z = i > 0;
                r11 = i < fx8Var.a0 - 1;
                if (efaVar.c != z || efaVar.d != r11) {
                    efaVar.c = z;
                    efaVar.d = r11;
                    int i10 = efaVar.b;
                    if (i10 != 0) {
                        efaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        efaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                lnb lnbVar = (lnb) view;
                i7 = ((e) fx8Var).currentAccount;
                SharedPreferences sharedPreferences4 = ce7.s1(i7).X3;
                if (i != fx8Var.F) {
                    if (i != fx8Var.G) {
                        if (i == fx8Var.Q) {
                            String i11 = b00.i("stories_", dr7.p(j2, j, false));
                            if (fx8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            lnbVar.f(sc6.M0(2131744393, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = dr7.p(j2, j, false);
                        lnbVar.f(sc6.M0(2131748283, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    lnbVar.f(sc6.M0(2131747643, null), fx8Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View kg5Var;
        kqb kqbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                kg5Var = new kg5(context, kqbVar);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
            case 1:
                kg5Var = new gpb(0, kqbVar, context);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
            case 2:
                kg5Var = new xnb(context, kqbVar);
                break;
            case 3:
                kg5Var = new nnb(context, kqbVar);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
            case 4:
                kg5Var = new q49(context, kqbVar);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
            case 5:
                kg5Var = new ldc(context, kqbVar);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
            case 6:
                kg5Var = new efa(context, (ck9) null);
                break;
            default:
                kg5Var = new lnb(context, kqbVar);
                nrb.h(pqb.d6, kqbVar, kg5Var);
                break;
        }
        return uv6.h(kg5Var, kg5Var, -1, -2);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        int i = na9Var.f;
        View view = na9Var.a;
        fx8 fx8Var = this.d;
        if (i == 0) {
            ((kg5) view).a(null, fx8Var.r);
            return;
        }
        if (i == 1) {
            gpb gpbVar = (gpb) view;
            if (na9Var.b() == fx8Var.Y) {
                gpbVar.a(null, true);
                return;
            } else {
                gpbVar.a(null, fx8Var.r);
                return;
            }
        }
        if (i == 2) {
            ((xnb) view).c(null, fx8Var.r);
            return;
        }
        if (i == 3) {
            ((nnb) view).a(null, fx8Var.r);
            return;
        }
        if (i == 4) {
            ((q49) view).b(null, fx8Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        lnb lnbVar = (lnb) view;
        if (na9Var.b() == fx8Var.G) {
            lnbVar.e(null, fx8Var.r);
        } else if (na9Var.b() == fx8Var.Q) {
            lnbVar.e(null, fx8Var.r);
        } else {
            lnbVar.e(null, true);
        }
    }
}
