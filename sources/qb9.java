// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qb9 extends tn9 {
    public final Context c;
    public final /* synthetic */ sb9 d;

    public qb9(sb9 sb9Var, Context context) {
        this.d = sb9Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int b = vo9Var.b();
        sb9 sb9Var = this.d;
        if (b == sb9Var.J) {
            return sb9Var.r;
        }
        if (vo9Var.b() == sb9Var.b0) {
            return true;
        }
        switch (vo9Var.f) {
        }
        return sb9Var.r;
    }

    @Override // zn9
    public final int b() {
        return this.d.d0;
    }

    @Override // zn9
    public final int d(int i) {
        sb9 sb9Var = this.d;
        if (i == sb9Var.x || i == sb9Var.P || i == sb9Var.Y || i == sb9Var.U) {
            return 0;
        }
        if (i == sb9Var.K || i == sb9Var.L || i == sb9Var.N || i == sb9Var.M || i == sb9Var.V || i == sb9Var.W || i == sb9Var.b0) {
            return 1;
        }
        if (i == sb9Var.S || i == sb9Var.a0 || i == sb9Var.O || i == sb9Var.X) {
            return 2;
        }
        if (i == sb9Var.Z) {
            return 3;
        }
        if (i == sb9Var.Q || i == sb9Var.R) {
            return 4;
        }
        if (i == sb9Var.y) {
            return 5;
        }
        if (i == sb9Var.H || i == sb9Var.c0) {
            return 6;
        }
        return (i == sb9Var.I || i == sb9Var.J || i == sb9Var.T) ? 7 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject O0;
        int i6;
        int i7;
        sb9 sb9Var = this.d;
        z6c z6cVar = sb9Var.e;
        long j = sb9Var.h;
        long j2 = sb9Var.f;
        int i8 = vo9Var.f;
        View view = vo9Var.a;
        switch (i8) {
            case 0:
                tr5 tr5Var = (tr5) view;
                if (i != sb9Var.x) {
                    if (i != sb9Var.P) {
                        if (i != sb9Var.Y) {
                            if (i == sb9Var.U) {
                                tr5Var.setText(uo6.M0(2131742724, null));
                                break;
                            }
                        } else {
                            tr5Var.setText(uo6.M0(2131747469, null));
                            break;
                        }
                    } else {
                        tr5Var.setText(uo6.M0(2131746203, null));
                        break;
                    }
                } else {
                    tr5Var.setText(uo6.M0(2131750354, null));
                    break;
                }
                break;
            case 1:
                u5c u5cVar = (u5c) view;
                String p = t48.p(j2, j, false);
                i2 = ((e) sb9Var).currentAccount;
                SharedPreferences sharedPreferences = cq7.w1(i2).c4;
                if (i != sb9Var.b0) {
                    f8c.X(u5cVar.getTextView(), d7c.A6, z6cVar);
                    if (i != sb9Var.K) {
                        if (i != sb9Var.V) {
                            if (i != sb9Var.L) {
                                if (i != sb9Var.N) {
                                    if (i != sb9Var.M) {
                                        if (i == sb9Var.W) {
                                            int g = jz6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            u5cVar.c(uo6.M0(2131743063, null), uo6.M0(2131748362, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        u5cVar.c(uo6.M0(2131743063, null), uo6.M0(2131743061, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    u5cVar.c(uo6.M0(2131743063, null), uo6.M0(2131744922, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                u5cVar.c(uo6.M0(2131743063, null), uo6.M0(2131743062, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = jz6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = jz6.g("smart_delay_", p, sharedPreferences, v28.J2);
                                        if (g2 != 0) {
                                            u5cVar.c(uo6.M0(2131744827, null), uo6.a0("SmartNotificationsInfo", null, 2131744825, Integer.valueOf(g2), uo6.G(g3 / 60, "Minutes", new Object[0])), false, sb9Var.N != -1);
                                            break;
                                        } else {
                                            u5cVar.c(uo6.M0(2131744827, null), uo6.M0(2131744826, null), false, sb9Var.N != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = jz6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        u5cVar.c(uo6.M0(2131747471, null), uo6.M0(2131747446, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    u5cVar.c(uo6.M0(2131747471, null), uo6.M0(2131747447, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                u5cVar.c(uo6.M0(2131747471, null), uo6.M0(2131747445, null), false, false);
                                                break;
                                            }
                                        } else {
                                            u5cVar.c(uo6.M0(2131747471, null), uo6.M0(2131747444, null), false, false);
                                            break;
                                        }
                                    } else {
                                        u5cVar.c(uo6.M0(2131747471, null), uo6.M0(2131747448, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = jz6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M0 = uo6.M0(2131743063, null);
                                                String M02 = uo6.M0(2131748362, null);
                                                if (sb9Var.M == -1 && sb9Var.N == -1) {
                                                    r11 = false;
                                                }
                                                u5cVar.c(M0, M02, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M03 = uo6.M0(2131743063, null);
                                            String M04 = uo6.M0(2131743061, null);
                                            if (sb9Var.M == -1 && sb9Var.N == -1) {
                                                r11 = false;
                                            }
                                            u5cVar.c(M03, M04, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M05 = uo6.M0(2131743063, null);
                                        String M06 = uo6.M0(2131744922, null);
                                        if (sb9Var.M == -1 && sb9Var.N == -1) {
                                            r11 = false;
                                        }
                                        u5cVar.c(M05, M06, false, r11);
                                        break;
                                    }
                                } else {
                                    String M07 = uo6.M0(2131743063, null);
                                    String M08 = uo6.M0(2131743062, null);
                                    if (sb9Var.M == -1 && sb9Var.N == -1) {
                                        r11 = false;
                                    }
                                    u5cVar.c(M07, M08, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(y50.i("ringtone_", p), uo6.M0(2131751522, null));
                            if (string.equals("NoSound")) {
                                string = uo6.M0(2131747720, null);
                            }
                            u5cVar.c(uo6.M0(2131742686, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(y50.i("sound_", p), uo6.M0(2131744807, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = sb9Var.getMediaDataController().D0.c(j3);
                            string2 = c == null ? uo6.M0(2131751602, null) : m58.n0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = uo6.M0(2131747720, null);
                        } else if (string2.equals("Default")) {
                            string2 = uo6.M0(2131744807, null);
                        }
                        u5cVar.c(uo6.M0(2131744810, null), string2, false, true);
                        break;
                    }
                } else {
                    u5cVar.b(uo6.M0(2131745665, null), false);
                    f8c.X(u5cVar.getTextView(), d7c.k7, z6cVar);
                    break;
                }
                break;
            case 2:
                m4c m4cVar = (m4c) view;
                m4cVar.setFixedSize(0);
                if (i != sb9Var.S) {
                    if (i != sb9Var.a0) {
                        if (i != sb9Var.O) {
                            if (i == sb9Var.X) {
                                m4cVar.setText(uo6.M0(2131742689, null));
                                break;
                            }
                        } else if (sb9Var.N != -1) {
                            m4cVar.setText(uo6.M0(2131746435, null));
                            break;
                        } else {
                            m4cVar.setText("");
                            break;
                        }
                    } else {
                        m4cVar.setText(uo6.M0(2131747467, null));
                        break;
                    }
                } else {
                    m4cVar.setText(uo6.M0(2131746202, null));
                    break;
                }
                break;
            case 3:
                c4c c4cVar = (c4c) view;
                String p2 = t48.p(j2, j, false);
                i3 = ((e) sb9Var).currentAccount;
                SharedPreferences sharedPreferences2 = cq7.w1(i3).c4;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? jz6.g("color_", p2, sharedPreferences2, -16776961) : im3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (c4c.f[i9] == g6) {
                            g6 = c4c.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                c4cVar.b(g6, uo6.M0(2131747468, null), false);
                break;
            case 4:
                cj9 cj9Var = (cj9) view;
                i4 = ((e) sb9Var).currentAccount;
                SharedPreferences sharedPreferences3 = cq7.w1(i4).c4;
                int g7 = jz6.g("popup_", t48.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(im3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != sb9Var.Q) {
                    if (i == sb9Var.R) {
                        cj9Var.c(uo6.M0(2131746664, null), g7 == 2, false);
                        cj9Var.setTag(2);
                        break;
                    }
                } else {
                    cj9Var.c(uo6.M0(2131746663, null), g7 == 1, true);
                    cj9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                uuc uucVar = (uuc) view;
                if (im3.D(j2)) {
                    i6 = ((e) sb9Var).currentAccount;
                    O0 = cq7.w1(i6).b2(Long.valueOf(j2));
                } else {
                    i5 = ((e) sb9Var).currentAccount;
                    O0 = cq7.w1(i5).O0(Long.valueOf(-j2));
                }
                uucVar.a(null, O0);
                break;
            case 6:
                qua quaVar = (qua) view;
                boolean z = i > 0;
                r11 = i < sb9Var.d0 - 1;
                if (quaVar.c != z || quaVar.d != r11) {
                    quaVar.c = z;
                    quaVar.d = r11;
                    int i10 = quaVar.b;
                    if (i10 != 0) {
                        quaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        quaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                a4c a4cVar = (a4c) view;
                i7 = ((e) sb9Var).currentAccount;
                SharedPreferences sharedPreferences4 = cq7.w1(i7).c4;
                if (i != sb9Var.I) {
                    if (i != sb9Var.J) {
                        if (i == sb9Var.T) {
                            String i11 = y50.i("stories_", t48.p(j2, j, false));
                            if (sb9Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            a4cVar.f(uo6.M0(2131744197, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = t48.p(j2, j, false);
                        a4cVar.f(uo6.M0(2131748176, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    a4cVar.f(uo6.M0(2131747489, null), sb9Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View tr5Var;
        z6c z6cVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                tr5Var = new tr5(context, z6cVar);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
            case 1:
                tr5Var = new u5c(0, z6cVar, context);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
            case 2:
                tr5Var = new m4c(context, z6cVar);
                break;
            case 3:
                tr5Var = new c4c(context, z6cVar);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
            case 4:
                tr5Var = new cj9(context, z6cVar);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
            case 5:
                tr5Var = new uuc(context, z6cVar);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
            case 6:
                tr5Var = new qua(context, (hd9) null);
                break;
            default:
                tr5Var = new a4c(context, z6cVar);
                f8c.h(d7c.X5, z6cVar, tr5Var);
                break;
        }
        return jz6.h(tr5Var, tr5Var, -1, -2);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        int i = vo9Var.f;
        View view = vo9Var.a;
        sb9 sb9Var = this.d;
        if (i == 0) {
            ((tr5) view).a(null, sb9Var.r);
            return;
        }
        if (i == 1) {
            u5c u5cVar = (u5c) view;
            if (vo9Var.b() == sb9Var.b0) {
                u5cVar.a(null, true);
                return;
            } else {
                u5cVar.a(null, sb9Var.r);
                return;
            }
        }
        if (i == 2) {
            ((m4c) view).c(null, sb9Var.r);
            return;
        }
        if (i == 3) {
            ((c4c) view).a(null, sb9Var.r);
            return;
        }
        if (i == 4) {
            ((cj9) view).b(null, sb9Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        a4c a4cVar = (a4c) view;
        if (vo9Var.b() == sb9Var.J) {
            a4cVar.e(null, sb9Var.r);
        } else if (vo9Var.b() == sb9Var.T) {
            a4cVar.e(null, sb9Var.r);
        } else {
            a4cVar.e(null, true);
        }
    }
}
