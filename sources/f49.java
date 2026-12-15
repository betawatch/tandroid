// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f49 extends fg9 {
    public final Context c;
    public final /* synthetic */ h49 d;

    public f49(h49 h49Var, Context context) {
        this.d = h49Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int b = hh9Var.b();
        h49 h49Var = this.d;
        if (b == h49Var.G) {
            return h49Var.r;
        }
        if (hh9Var.b() == h49Var.Y) {
            return true;
        }
        switch (hh9Var.f) {
        }
        return h49Var.r;
    }

    @Override // lg9
    public final int b() {
        return this.d.a0;
    }

    @Override // lg9
    public final int d(int i) {
        h49 h49Var = this.d;
        if (i == h49Var.x || i == h49Var.M || i == h49Var.V || i == h49Var.R) {
            return 0;
        }
        if (i == h49Var.H || i == h49Var.I || i == h49Var.K || i == h49Var.J || i == h49Var.S || i == h49Var.T || i == h49Var.Y) {
            return 1;
        }
        if (i == h49Var.P || i == h49Var.X || i == h49Var.L || i == h49Var.U) {
            return 2;
        }
        if (i == h49Var.W) {
            return 3;
        }
        if (i == h49Var.N || i == h49Var.O) {
            return 4;
        }
        if (i == h49Var.y) {
            return 5;
        }
        if (i == h49Var.E || i == h49Var.Z) {
            return 6;
        }
        return (i == h49Var.F || i == h49Var.G || i == h49Var.Q) ? 7 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        h49 h49Var = this.d;
        cyb cybVar = h49Var.e;
        long j = h49Var.h;
        long j2 = h49Var.f;
        int i8 = hh9Var.f;
        View view = hh9Var.a;
        switch (i8) {
            case 0:
                yl5 yl5Var = (yl5) view;
                if (i != h49Var.x) {
                    if (i != h49Var.M) {
                        if (i != h49Var.V) {
                            if (i == h49Var.R) {
                                yl5Var.setText(ki6.M0(2131742833, null));
                                break;
                            }
                        } else {
                            yl5Var.setText(ki6.M0(2131747546, null));
                            break;
                        }
                    } else {
                        yl5Var.setText(ki6.M0(2131746281, null));
                        break;
                    }
                } else {
                    yl5Var.setText(ki6.M0(2131750425, null));
                    break;
                }
                break;
            case 1:
                ywb ywbVar = (ywb) view;
                String p = sx7.p(j2, j, false);
                i2 = ((e) h49Var).currentAccount;
                SharedPreferences sharedPreferences = oj7.s1(i2).Z3;
                if (i != h49Var.Y) {
                    izb.X(ywbVar.getTextView(), gyb.A6, cybVar);
                    if (i != h49Var.H) {
                        if (i != h49Var.S) {
                            if (i != h49Var.I) {
                                if (i != h49Var.K) {
                                    if (i != h49Var.J) {
                                        if (i == h49Var.T) {
                                            int g = g37.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            ywbVar.c(ki6.M0(2131743172, null), ki6.M0(2131748441, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        ywbVar.c(ki6.M0(2131743172, null), ki6.M0(2131743170, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    ywbVar.c(ki6.M0(2131743172, null), ki6.M0(2131745000, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                ywbVar.c(ki6.M0(2131743172, null), ki6.M0(2131743171, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = g37.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = g37.g("smart_delay_", p, sharedPreferences, uv7.J2);
                                        if (g2 != 0) {
                                            ywbVar.c(ki6.M0(2131744934, null), ki6.a0("SmartNotificationsInfo", null, 2131744932, Integer.valueOf(g2), ki6.G(g3 / 60, "Minutes", new Object[0])), false, h49Var.K != -1);
                                            break;
                                        } else {
                                            ywbVar.c(ki6.M0(2131744934, null), ki6.M0(2131744933, null), false, h49Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = g37.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        ywbVar.c(ki6.M0(2131747548, null), ki6.M0(2131747523, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    ywbVar.c(ki6.M0(2131747548, null), ki6.M0(2131747524, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                ywbVar.c(ki6.M0(2131747548, null), ki6.M0(2131747522, null), false, false);
                                                break;
                                            }
                                        } else {
                                            ywbVar.c(ki6.M0(2131747548, null), ki6.M0(2131747521, null), false, false);
                                            break;
                                        }
                                    } else {
                                        ywbVar.c(ki6.M0(2131747548, null), ki6.M0(2131747525, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = g37.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = ki6.M0(2131743172, null);
                                                String M03 = ki6.M0(2131748441, null);
                                                if (h49Var.J == -1 && h49Var.K == -1) {
                                                    r11 = false;
                                                }
                                                ywbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = ki6.M0(2131743172, null);
                                            String M05 = ki6.M0(2131743170, null);
                                            if (h49Var.J == -1 && h49Var.K == -1) {
                                                r11 = false;
                                            }
                                            ywbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = ki6.M0(2131743172, null);
                                        String M07 = ki6.M0(2131745000, null);
                                        if (h49Var.J == -1 && h49Var.K == -1) {
                                            r11 = false;
                                        }
                                        ywbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = ki6.M0(2131743172, null);
                                    String M09 = ki6.M0(2131743171, null);
                                    if (h49Var.J == -1 && h49Var.K == -1) {
                                        r11 = false;
                                    }
                                    ywbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(o40.j("ringtone_", p), ki6.M0(2131751558, null));
                            if (string.equals("NoSound")) {
                                string = ki6.M0(2131747797, null);
                            }
                            ywbVar.c(ki6.M0(2131742795, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(o40.j("sound_", p), ki6.M0(2131744914, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = h49Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? ki6.M0(2131751638, null) : ky7.h0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = ki6.M0(2131747797, null);
                        } else if (string2.equals("Default")) {
                            string2 = ki6.M0(2131744914, null);
                        }
                        ywbVar.c(ki6.M0(2131744917, null), string2, false, true);
                        break;
                    }
                } else {
                    ywbVar.b(ki6.M0(2131745743, null), false);
                    izb.X(ywbVar.getTextView(), gyb.k7, cybVar);
                    break;
                }
                break;
            case 2:
                qvb qvbVar = (qvb) view;
                qvbVar.setFixedSize(0);
                if (i != h49Var.P) {
                    if (i != h49Var.X) {
                        if (i != h49Var.L) {
                            if (i == h49Var.U) {
                                qvbVar.setText(ki6.M0(2131742798, null));
                                break;
                            }
                        } else if (h49Var.K != -1) {
                            qvbVar.setText(ki6.M0(2131746513, null));
                            break;
                        } else {
                            qvbVar.setText("");
                            break;
                        }
                    } else {
                        qvbVar.setText(ki6.M0(2131747544, null));
                        break;
                    }
                } else {
                    qvbVar.setText(ki6.M0(2131746280, null));
                    break;
                }
                break;
            case 3:
                gvb gvbVar = (gvb) view;
                String p2 = sx7.p(j2, j, false);
                i3 = ((e) h49Var).currentAccount;
                SharedPreferences sharedPreferences2 = oj7.s1(i3).Z3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? g37.g("color_", p2, sharedPreferences2, -16776961) : si3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (gvb.f[i9] == g6) {
                            g6 = gvb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                gvbVar.b(g6, ki6.M0(2131747545, null), false);
                break;
            case 4:
                nb9 nb9Var = (nb9) view;
                i4 = ((e) h49Var).currentAccount;
                SharedPreferences sharedPreferences3 = oj7.s1(i4).Z3;
                int g7 = g37.g("popup_", sx7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(si3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != h49Var.N) {
                    if (i == h49Var.O) {
                        nb9Var.c(ki6.M0(2131746742, null), g7 == 2, false);
                        nb9Var.setTag(2);
                        break;
                    }
                } else {
                    nb9Var.c(ki6.M0(2131746741, null), g7 == 1, true);
                    nb9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                dlc dlcVar = (dlc) view;
                if (si3.D(j2)) {
                    i6 = ((e) h49Var).currentAccount;
                    M0 = oj7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) h49Var).currentAccount;
                    M0 = oj7.s1(i5).M0(Long.valueOf(-j2));
                }
                dlcVar.a(null, M0);
                break;
            case 6:
                cma cmaVar = (cma) view;
                boolean z = i > 0;
                r11 = i < h49Var.a0 - 1;
                if (cmaVar.c != z || cmaVar.d != r11) {
                    cmaVar.c = z;
                    cmaVar.d = r11;
                    int i10 = cmaVar.b;
                    if (i10 != 0) {
                        cmaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        cmaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                evb evbVar = (evb) view;
                i7 = ((e) h49Var).currentAccount;
                SharedPreferences sharedPreferences4 = oj7.s1(i7).Z3;
                if (i != h49Var.F) {
                    if (i != h49Var.G) {
                        if (i == h49Var.Q) {
                            String j4 = o40.j("stories_", sx7.p(j2, j, false));
                            if (h49Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            evbVar.f(ki6.M0(2131744304, null), sharedPreferences4.getBoolean(j4, r12), true);
                            break;
                        }
                    } else {
                        String p3 = sx7.p(j2, j, false);
                        evbVar.f(ki6.M0(2131748255, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    evbVar.f(ki6.M0(2131747566, null), h49Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View yl5Var;
        cyb cybVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                yl5Var = new yl5(context, cybVar);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
            case 1:
                yl5Var = new ywb(0, cybVar, context);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
            case 2:
                yl5Var = new qvb(context, cybVar);
                break;
            case 3:
                yl5Var = new gvb(context, cybVar);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
            case 4:
                yl5Var = new nb9(context, cybVar);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
            case 5:
                yl5Var = new dlc(context, cybVar);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
            case 6:
                yl5Var = new cma(context, (ss9) null);
                break;
            default:
                yl5Var = new evb(context, cybVar);
                izb.h(gyb.X5, cybVar, yl5Var);
                break;
        }
        return g37.h(yl5Var, yl5Var, -1, -2);
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        int i = hh9Var.f;
        View view = hh9Var.a;
        h49 h49Var = this.d;
        if (i == 0) {
            ((yl5) view).a(null, h49Var.r);
            return;
        }
        if (i == 1) {
            ywb ywbVar = (ywb) view;
            if (hh9Var.b() == h49Var.Y) {
                ywbVar.a(null, true);
                return;
            } else {
                ywbVar.a(null, h49Var.r);
                return;
            }
        }
        if (i == 2) {
            ((qvb) view).c(null, h49Var.r);
            return;
        }
        if (i == 3) {
            ((gvb) view).a(null, h49Var.r);
            return;
        }
        if (i == 4) {
            ((nb9) view).b(null, h49Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        evb evbVar = (evb) view;
        if (hh9Var.b() == h49Var.G) {
            evbVar.e(null, h49Var.r);
        } else if (hh9Var.b() == h49Var.Q) {
            evbVar.e(null, h49Var.r);
        } else {
            evbVar.e(null, true);
        }
    }
}
