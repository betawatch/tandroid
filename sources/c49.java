// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c49 extends cg9 {
    public final Context c;
    public final /* synthetic */ e49 d;

    public c49(e49 e49Var, Context context) {
        this.d = e49Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int b = eh9Var.b();
        e49 e49Var = this.d;
        if (b == e49Var.G) {
            return e49Var.r;
        }
        if (eh9Var.b() == e49Var.Y) {
            return true;
        }
        switch (eh9Var.f) {
        }
        return e49Var.r;
    }

    @Override // ig9
    public final int b() {
        return this.d.a0;
    }

    @Override // ig9
    public final int d(int i) {
        e49 e49Var = this.d;
        if (i == e49Var.x || i == e49Var.M || i == e49Var.V || i == e49Var.R) {
            return 0;
        }
        if (i == e49Var.H || i == e49Var.I || i == e49Var.K || i == e49Var.J || i == e49Var.S || i == e49Var.T || i == e49Var.Y) {
            return 1;
        }
        if (i == e49Var.P || i == e49Var.X || i == e49Var.L || i == e49Var.U) {
            return 2;
        }
        if (i == e49Var.W) {
            return 3;
        }
        if (i == e49Var.N || i == e49Var.O) {
            return 4;
        }
        if (i == e49Var.y) {
            return 5;
        }
        if (i == e49Var.E || i == e49Var.Z) {
            return 6;
        }
        return (i == e49Var.F || i == e49Var.G || i == e49Var.Q) ? 7 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        e49 e49Var = this.d;
        yxb yxbVar = e49Var.e;
        long j = e49Var.h;
        long j2 = e49Var.f;
        int i8 = eh9Var.f;
        View view = eh9Var.a;
        switch (i8) {
            case 0:
                vl5 vl5Var = (vl5) view;
                if (i != e49Var.x) {
                    if (i != e49Var.M) {
                        if (i != e49Var.V) {
                            if (i == e49Var.R) {
                                vl5Var.setText(hi6.M0(2131742833, null));
                                break;
                            }
                        } else {
                            vl5Var.setText(hi6.M0(2131747546, null));
                            break;
                        }
                    } else {
                        vl5Var.setText(hi6.M0(2131746281, null));
                        break;
                    }
                } else {
                    vl5Var.setText(hi6.M0(2131750425, null));
                    break;
                }
                break;
            case 1:
                uwb uwbVar = (uwb) view;
                String p = px7.p(j2, j, false);
                i2 = ((e) e49Var).currentAccount;
                SharedPreferences sharedPreferences = lj7.s1(i2).Z3;
                if (i != e49Var.Y) {
                    ezb.X(uwbVar.getTextView(), cyb.A6, yxbVar);
                    if (i != e49Var.H) {
                        if (i != e49Var.S) {
                            if (i != e49Var.I) {
                                if (i != e49Var.K) {
                                    if (i != e49Var.J) {
                                        if (i == e49Var.T) {
                                            int g = d37.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            uwbVar.c(hi6.M0(2131743172, null), hi6.M0(2131748441, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        uwbVar.c(hi6.M0(2131743172, null), hi6.M0(2131743170, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    uwbVar.c(hi6.M0(2131743172, null), hi6.M0(2131745000, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                uwbVar.c(hi6.M0(2131743172, null), hi6.M0(2131743171, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = d37.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = d37.g("smart_delay_", p, sharedPreferences, rv7.J2);
                                        if (g2 != 0) {
                                            uwbVar.c(hi6.M0(2131744934, null), hi6.a0("SmartNotificationsInfo", null, 2131744932, Integer.valueOf(g2), hi6.G(g3 / 60, "Minutes", new Object[0])), false, e49Var.K != -1);
                                            break;
                                        } else {
                                            uwbVar.c(hi6.M0(2131744934, null), hi6.M0(2131744933, null), false, e49Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = d37.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        uwbVar.c(hi6.M0(2131747548, null), hi6.M0(2131747523, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    uwbVar.c(hi6.M0(2131747548, null), hi6.M0(2131747524, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                uwbVar.c(hi6.M0(2131747548, null), hi6.M0(2131747522, null), false, false);
                                                break;
                                            }
                                        } else {
                                            uwbVar.c(hi6.M0(2131747548, null), hi6.M0(2131747521, null), false, false);
                                            break;
                                        }
                                    } else {
                                        uwbVar.c(hi6.M0(2131747548, null), hi6.M0(2131747525, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = d37.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = hi6.M0(2131743172, null);
                                                String M03 = hi6.M0(2131748441, null);
                                                if (e49Var.J == -1 && e49Var.K == -1) {
                                                    r11 = false;
                                                }
                                                uwbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = hi6.M0(2131743172, null);
                                            String M05 = hi6.M0(2131743170, null);
                                            if (e49Var.J == -1 && e49Var.K == -1) {
                                                r11 = false;
                                            }
                                            uwbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = hi6.M0(2131743172, null);
                                        String M07 = hi6.M0(2131745000, null);
                                        if (e49Var.J == -1 && e49Var.K == -1) {
                                            r11 = false;
                                        }
                                        uwbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = hi6.M0(2131743172, null);
                                    String M09 = hi6.M0(2131743171, null);
                                    if (e49Var.J == -1 && e49Var.K == -1) {
                                        r11 = false;
                                    }
                                    uwbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(o40.j("ringtone_", p), hi6.M0(2131751558, null));
                            if (string.equals("NoSound")) {
                                string = hi6.M0(2131747797, null);
                            }
                            uwbVar.c(hi6.M0(2131742795, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(o40.j("sound_", p), hi6.M0(2131744914, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = e49Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? hi6.M0(2131751638, null) : hy7.h0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = hi6.M0(2131747797, null);
                        } else if (string2.equals("Default")) {
                            string2 = hi6.M0(2131744914, null);
                        }
                        uwbVar.c(hi6.M0(2131744917, null), string2, false, true);
                        break;
                    }
                } else {
                    uwbVar.b(hi6.M0(2131745743, null), false);
                    ezb.X(uwbVar.getTextView(), cyb.k7, yxbVar);
                    break;
                }
                break;
            case 2:
                mvb mvbVar = (mvb) view;
                mvbVar.setFixedSize(0);
                if (i != e49Var.P) {
                    if (i != e49Var.X) {
                        if (i != e49Var.L) {
                            if (i == e49Var.U) {
                                mvbVar.setText(hi6.M0(2131742798, null));
                                break;
                            }
                        } else if (e49Var.K != -1) {
                            mvbVar.setText(hi6.M0(2131746513, null));
                            break;
                        } else {
                            mvbVar.setText("");
                            break;
                        }
                    } else {
                        mvbVar.setText(hi6.M0(2131747544, null));
                        break;
                    }
                } else {
                    mvbVar.setText(hi6.M0(2131746280, null));
                    break;
                }
                break;
            case 3:
                cvb cvbVar = (cvb) view;
                String p2 = px7.p(j2, j, false);
                i3 = ((e) e49Var).currentAccount;
                SharedPreferences sharedPreferences2 = lj7.s1(i3).Z3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? d37.g("color_", p2, sharedPreferences2, -16776961) : si3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (cvb.f[i9] == g6) {
                            g6 = cvb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                cvbVar.b(g6, hi6.M0(2131747545, null), false);
                break;
            case 4:
                kb9 kb9Var = (kb9) view;
                i4 = ((e) e49Var).currentAccount;
                SharedPreferences sharedPreferences3 = lj7.s1(i4).Z3;
                int g7 = d37.g("popup_", px7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(si3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != e49Var.N) {
                    if (i == e49Var.O) {
                        kb9Var.c(hi6.M0(2131746742, null), g7 == 2, false);
                        kb9Var.setTag(2);
                        break;
                    }
                } else {
                    kb9Var.c(hi6.M0(2131746741, null), g7 == 1, true);
                    kb9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                zkc zkcVar = (zkc) view;
                if (si3.D(j2)) {
                    i6 = ((e) e49Var).currentAccount;
                    M0 = lj7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) e49Var).currentAccount;
                    M0 = lj7.s1(i5).M0(Long.valueOf(-j2));
                }
                zkcVar.a(null, M0);
                break;
            case 6:
                zla zlaVar = (zla) view;
                boolean z = i > 0;
                r11 = i < e49Var.a0 - 1;
                if (zlaVar.c != z || zlaVar.d != r11) {
                    zlaVar.c = z;
                    zlaVar.d = r11;
                    int i10 = zlaVar.b;
                    if (i10 != 0) {
                        zlaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        zlaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                avb avbVar = (avb) view;
                i7 = ((e) e49Var).currentAccount;
                SharedPreferences sharedPreferences4 = lj7.s1(i7).Z3;
                if (i != e49Var.F) {
                    if (i != e49Var.G) {
                        if (i == e49Var.Q) {
                            String j4 = o40.j("stories_", px7.p(j2, j, false));
                            if (e49Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            avbVar.f(hi6.M0(2131744304, null), sharedPreferences4.getBoolean(j4, r12), true);
                            break;
                        }
                    } else {
                        String p3 = px7.p(j2, j, false);
                        avbVar.f(hi6.M0(2131748255, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    avbVar.f(hi6.M0(2131747566, null), e49Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View vl5Var;
        yxb yxbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                vl5Var = new vl5(context, yxbVar);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
            case 1:
                vl5Var = new uwb(0, yxbVar, context);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
            case 2:
                vl5Var = new mvb(context, yxbVar);
                break;
            case 3:
                vl5Var = new cvb(context, yxbVar);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
            case 4:
                vl5Var = new kb9(context, yxbVar);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
            case 5:
                vl5Var = new zkc(context, yxbVar);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
            case 6:
                vl5Var = new zla(context, (ps9) null);
                break;
            default:
                vl5Var = new avb(context, yxbVar);
                ezb.h(cyb.X5, yxbVar, vl5Var);
                break;
        }
        return d37.h(vl5Var, vl5Var, -1, -2);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        int i = eh9Var.f;
        View view = eh9Var.a;
        e49 e49Var = this.d;
        if (i == 0) {
            ((vl5) view).a(null, e49Var.r);
            return;
        }
        if (i == 1) {
            uwb uwbVar = (uwb) view;
            if (eh9Var.b() == e49Var.Y) {
                uwbVar.a(null, true);
                return;
            } else {
                uwbVar.a(null, e49Var.r);
                return;
            }
        }
        if (i == 2) {
            ((mvb) view).c(null, e49Var.r);
            return;
        }
        if (i == 3) {
            ((cvb) view).a(null, e49Var.r);
            return;
        }
        if (i == 4) {
            ((kb9) view).b(null, e49Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        avb avbVar = (avb) view;
        if (eh9Var.b() == e49Var.G) {
            avbVar.e(null, e49Var.r);
        } else if (eh9Var.b() == e49Var.Q) {
            avbVar.e(null, e49Var.r);
        } else {
            avbVar.e(null, true);
        }
    }
}
