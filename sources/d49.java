// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d49 extends dg9 {
    public final Context c;
    public final /* synthetic */ f49 d;

    public d49(f49 f49Var, Context context) {
        this.d = f49Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int b = fh9Var.b();
        f49 f49Var = this.d;
        if (b == f49Var.G) {
            return f49Var.r;
        }
        if (fh9Var.b() == f49Var.Y) {
            return true;
        }
        switch (fh9Var.f) {
        }
        return f49Var.r;
    }

    @Override // jg9
    public final int b() {
        return this.d.a0;
    }

    @Override // jg9
    public final int d(int i) {
        f49 f49Var = this.d;
        if (i == f49Var.x || i == f49Var.M || i == f49Var.V || i == f49Var.R) {
            return 0;
        }
        if (i == f49Var.H || i == f49Var.I || i == f49Var.K || i == f49Var.J || i == f49Var.S || i == f49Var.T || i == f49Var.Y) {
            return 1;
        }
        if (i == f49Var.P || i == f49Var.X || i == f49Var.L || i == f49Var.U) {
            return 2;
        }
        if (i == f49Var.W) {
            return 3;
        }
        if (i == f49Var.N || i == f49Var.O) {
            return 4;
        }
        if (i == f49Var.y) {
            return 5;
        }
        if (i == f49Var.E || i == f49Var.Z) {
            return 6;
        }
        return (i == f49Var.F || i == f49Var.G || i == f49Var.Q) ? 7 : 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        f49 f49Var = this.d;
        ayb aybVar = f49Var.e;
        long j = f49Var.h;
        long j2 = f49Var.f;
        int i8 = fh9Var.f;
        View view = fh9Var.a;
        switch (i8) {
            case 0:
                wl5 wl5Var = (wl5) view;
                if (i != f49Var.x) {
                    if (i != f49Var.M) {
                        if (i != f49Var.V) {
                            if (i == f49Var.R) {
                                wl5Var.setText(ii6.M0(2131742833, null));
                                break;
                            }
                        } else {
                            wl5Var.setText(ii6.M0(2131747546, null));
                            break;
                        }
                    } else {
                        wl5Var.setText(ii6.M0(2131746281, null));
                        break;
                    }
                } else {
                    wl5Var.setText(ii6.M0(2131750425, null));
                    break;
                }
                break;
            case 1:
                wwb wwbVar = (wwb) view;
                String p = qx7.p(j2, j, false);
                i2 = ((e) f49Var).currentAccount;
                SharedPreferences sharedPreferences = mj7.s1(i2).Z3;
                if (i != f49Var.Y) {
                    gzb.X(wwbVar.getTextView(), eyb.A6, aybVar);
                    if (i != f49Var.H) {
                        if (i != f49Var.S) {
                            if (i != f49Var.I) {
                                if (i != f49Var.K) {
                                    if (i != f49Var.J) {
                                        if (i == f49Var.T) {
                                            int g = e37.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            wwbVar.c(ii6.M0(2131743172, null), ii6.M0(2131748441, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        wwbVar.c(ii6.M0(2131743172, null), ii6.M0(2131743170, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    wwbVar.c(ii6.M0(2131743172, null), ii6.M0(2131745000, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                wwbVar.c(ii6.M0(2131743172, null), ii6.M0(2131743171, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = e37.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = e37.g("smart_delay_", p, sharedPreferences, sv7.J2);
                                        if (g2 != 0) {
                                            wwbVar.c(ii6.M0(2131744934, null), ii6.a0("SmartNotificationsInfo", null, 2131744932, Integer.valueOf(g2), ii6.G(g3 / 60, "Minutes", new Object[0])), false, f49Var.K != -1);
                                            break;
                                        } else {
                                            wwbVar.c(ii6.M0(2131744934, null), ii6.M0(2131744933, null), false, f49Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = e37.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        wwbVar.c(ii6.M0(2131747548, null), ii6.M0(2131747523, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    wwbVar.c(ii6.M0(2131747548, null), ii6.M0(2131747524, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                wwbVar.c(ii6.M0(2131747548, null), ii6.M0(2131747522, null), false, false);
                                                break;
                                            }
                                        } else {
                                            wwbVar.c(ii6.M0(2131747548, null), ii6.M0(2131747521, null), false, false);
                                            break;
                                        }
                                    } else {
                                        wwbVar.c(ii6.M0(2131747548, null), ii6.M0(2131747525, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = e37.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = ii6.M0(2131743172, null);
                                                String M03 = ii6.M0(2131748441, null);
                                                if (f49Var.J == -1 && f49Var.K == -1) {
                                                    r11 = false;
                                                }
                                                wwbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = ii6.M0(2131743172, null);
                                            String M05 = ii6.M0(2131743170, null);
                                            if (f49Var.J == -1 && f49Var.K == -1) {
                                                r11 = false;
                                            }
                                            wwbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = ii6.M0(2131743172, null);
                                        String M07 = ii6.M0(2131745000, null);
                                        if (f49Var.J == -1 && f49Var.K == -1) {
                                            r11 = false;
                                        }
                                        wwbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = ii6.M0(2131743172, null);
                                    String M09 = ii6.M0(2131743171, null);
                                    if (f49Var.J == -1 && f49Var.K == -1) {
                                        r11 = false;
                                    }
                                    wwbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(o40.j("ringtone_", p), ii6.M0(2131751558, null));
                            if (string.equals("NoSound")) {
                                string = ii6.M0(2131747797, null);
                            }
                            wwbVar.c(ii6.M0(2131742795, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(o40.j("sound_", p), ii6.M0(2131744914, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = f49Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? ii6.M0(2131751638, null) : iy7.h0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = ii6.M0(2131747797, null);
                        } else if (string2.equals("Default")) {
                            string2 = ii6.M0(2131744914, null);
                        }
                        wwbVar.c(ii6.M0(2131744917, null), string2, false, true);
                        break;
                    }
                } else {
                    wwbVar.b(ii6.M0(2131745743, null), false);
                    gzb.X(wwbVar.getTextView(), eyb.k7, aybVar);
                    break;
                }
                break;
            case 2:
                ovb ovbVar = (ovb) view;
                ovbVar.setFixedSize(0);
                if (i != f49Var.P) {
                    if (i != f49Var.X) {
                        if (i != f49Var.L) {
                            if (i == f49Var.U) {
                                ovbVar.setText(ii6.M0(2131742798, null));
                                break;
                            }
                        } else if (f49Var.K != -1) {
                            ovbVar.setText(ii6.M0(2131746513, null));
                            break;
                        } else {
                            ovbVar.setText("");
                            break;
                        }
                    } else {
                        ovbVar.setText(ii6.M0(2131747544, null));
                        break;
                    }
                } else {
                    ovbVar.setText(ii6.M0(2131746280, null));
                    break;
                }
                break;
            case 3:
                evb evbVar = (evb) view;
                String p2 = qx7.p(j2, j, false);
                i3 = ((e) f49Var).currentAccount;
                SharedPreferences sharedPreferences2 = mj7.s1(i3).Z3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? e37.g("color_", p2, sharedPreferences2, -16776961) : si3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (evb.f[i9] == g6) {
                            g6 = evb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                evbVar.b(g6, ii6.M0(2131747545, null), false);
                break;
            case 4:
                lb9 lb9Var = (lb9) view;
                i4 = ((e) f49Var).currentAccount;
                SharedPreferences sharedPreferences3 = mj7.s1(i4).Z3;
                int g7 = e37.g("popup_", qx7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(si3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != f49Var.N) {
                    if (i == f49Var.O) {
                        lb9Var.c(ii6.M0(2131746742, null), g7 == 2, false);
                        lb9Var.setTag(2);
                        break;
                    }
                } else {
                    lb9Var.c(ii6.M0(2131746741, null), g7 == 1, true);
                    lb9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                blc blcVar = (blc) view;
                if (si3.D(j2)) {
                    i6 = ((e) f49Var).currentAccount;
                    M0 = mj7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) f49Var).currentAccount;
                    M0 = mj7.s1(i5).M0(Long.valueOf(-j2));
                }
                blcVar.a(null, M0);
                break;
            case 6:
                ama amaVar = (ama) view;
                boolean z = i > 0;
                r11 = i < f49Var.a0 - 1;
                if (amaVar.c != z || amaVar.d != r11) {
                    amaVar.c = z;
                    amaVar.d = r11;
                    int i10 = amaVar.b;
                    if (i10 != 0) {
                        amaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        amaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                cvb cvbVar = (cvb) view;
                i7 = ((e) f49Var).currentAccount;
                SharedPreferences sharedPreferences4 = mj7.s1(i7).Z3;
                if (i != f49Var.F) {
                    if (i != f49Var.G) {
                        if (i == f49Var.Q) {
                            String j4 = o40.j("stories_", qx7.p(j2, j, false));
                            if (f49Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            cvbVar.f(ii6.M0(2131744304, null), sharedPreferences4.getBoolean(j4, r12), true);
                            break;
                        }
                    } else {
                        String p3 = qx7.p(j2, j, false);
                        cvbVar.f(ii6.M0(2131748255, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    cvbVar.f(ii6.M0(2131747566, null), f49Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View wl5Var;
        ayb aybVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                wl5Var = new wl5(context, aybVar);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
            case 1:
                wl5Var = new wwb(0, aybVar, context);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
            case 2:
                wl5Var = new ovb(context, aybVar);
                break;
            case 3:
                wl5Var = new evb(context, aybVar);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
            case 4:
                wl5Var = new lb9(context, aybVar);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
            case 5:
                wl5Var = new blc(context, aybVar);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
            case 6:
                wl5Var = new ama(context, (qs9) null);
                break;
            default:
                wl5Var = new cvb(context, aybVar);
                gzb.h(eyb.X5, aybVar, wl5Var);
                break;
        }
        return e37.h(wl5Var, wl5Var, -1, -2);
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        int i = fh9Var.f;
        View view = fh9Var.a;
        f49 f49Var = this.d;
        if (i == 0) {
            ((wl5) view).a(null, f49Var.r);
            return;
        }
        if (i == 1) {
            wwb wwbVar = (wwb) view;
            if (fh9Var.b() == f49Var.Y) {
                wwbVar.a(null, true);
                return;
            } else {
                wwbVar.a(null, f49Var.r);
                return;
            }
        }
        if (i == 2) {
            ((ovb) view).c(null, f49Var.r);
            return;
        }
        if (i == 3) {
            ((evb) view).a(null, f49Var.r);
            return;
        }
        if (i == 4) {
            ((lb9) view).b(null, f49Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        cvb cvbVar = (cvb) view;
        if (fh9Var.b() == f49Var.G) {
            cvbVar.e(null, f49Var.r);
        } else if (fh9Var.b() == f49Var.Q) {
            cvbVar.e(null, f49Var.r);
        } else {
            cvbVar.e(null, true);
        }
    }
}
