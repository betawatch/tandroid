// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mb9 extends on9 {
    public final Context c;
    public final /* synthetic */ ob9 d;

    public mb9(ob9 ob9Var, Context context) {
        this.d = ob9Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int b = qo9Var.b();
        ob9 ob9Var = this.d;
        if (b == ob9Var.J) {
            return ob9Var.r;
        }
        if (qo9Var.b() == ob9Var.b0) {
            return true;
        }
        switch (qo9Var.f) {
        }
        return ob9Var.r;
    }

    @Override // un9
    public final int b() {
        return this.d.d0;
    }

    @Override // un9
    public final int d(int i) {
        ob9 ob9Var = this.d;
        if (i == ob9Var.x || i == ob9Var.P || i == ob9Var.Y || i == ob9Var.U) {
            return 0;
        }
        if (i == ob9Var.K || i == ob9Var.L || i == ob9Var.N || i == ob9Var.M || i == ob9Var.V || i == ob9Var.W || i == ob9Var.b0) {
            return 1;
        }
        if (i == ob9Var.S || i == ob9Var.a0 || i == ob9Var.O || i == ob9Var.X) {
            return 2;
        }
        if (i == ob9Var.Z) {
            return 3;
        }
        if (i == ob9Var.Q || i == ob9Var.R) {
            return 4;
        }
        if (i == ob9Var.y) {
            return 5;
        }
        if (i == ob9Var.H || i == ob9Var.c0) {
            return 6;
        }
        return (i == ob9Var.I || i == ob9Var.J || i == ob9Var.T) ? 7 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject O0;
        int i6;
        int i7;
        ob9 ob9Var = this.d;
        bqd bqdVar = ob9Var.e;
        long j = ob9Var.h;
        long j2 = ob9Var.f;
        int i8 = qo9Var.f;
        View view = qo9Var.a;
        switch (i8) {
            case 0:
                mr5 mr5Var = (mr5) view;
                if (i != ob9Var.x) {
                    if (i != ob9Var.P) {
                        if (i != ob9Var.Y) {
                            if (i == ob9Var.U) {
                                mr5Var.setText(oo6.M0(2131742724, null));
                                break;
                            }
                        } else {
                            mr5Var.setText(oo6.M0(2131747469, null));
                            break;
                        }
                    } else {
                        mr5Var.setText(oo6.M0(2131746203, null));
                        break;
                    }
                } else {
                    mr5Var.setText(oo6.M0(2131750354, null));
                    break;
                }
                break;
            case 1:
                wod wodVar = (wod) view;
                String p = o48.p(j2, j, false);
                i2 = ((e) ob9Var).currentAccount;
                SharedPreferences sharedPreferences = wp7.w1(i2).c4;
                if (i != ob9Var.b0) {
                    hrd.X(wodVar.getTextView(), fqd.A6, bqdVar);
                    if (i != ob9Var.K) {
                        if (i != ob9Var.V) {
                            if (i != ob9Var.L) {
                                if (i != ob9Var.N) {
                                    if (i != ob9Var.M) {
                                        if (i == ob9Var.W) {
                                            int g = cz6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            wodVar.c(oo6.M0(2131743063, null), oo6.M0(2131748362, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        wodVar.c(oo6.M0(2131743063, null), oo6.M0(2131743061, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    wodVar.c(oo6.M0(2131743063, null), oo6.M0(2131744922, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                wodVar.c(oo6.M0(2131743063, null), oo6.M0(2131743062, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = cz6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = cz6.g("smart_delay_", p, sharedPreferences, q28.J2);
                                        if (g2 != 0) {
                                            wodVar.c(oo6.M0(2131744827, null), oo6.a0("SmartNotificationsInfo", null, 2131744825, Integer.valueOf(g2), oo6.G(g3 / 60, "Minutes", new Object[0])), false, ob9Var.N != -1);
                                            break;
                                        } else {
                                            wodVar.c(oo6.M0(2131744827, null), oo6.M0(2131744826, null), false, ob9Var.N != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = cz6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        wodVar.c(oo6.M0(2131747471, null), oo6.M0(2131747446, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    wodVar.c(oo6.M0(2131747471, null), oo6.M0(2131747447, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                wodVar.c(oo6.M0(2131747471, null), oo6.M0(2131747445, null), false, false);
                                                break;
                                            }
                                        } else {
                                            wodVar.c(oo6.M0(2131747471, null), oo6.M0(2131747444, null), false, false);
                                            break;
                                        }
                                    } else {
                                        wodVar.c(oo6.M0(2131747471, null), oo6.M0(2131747448, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = cz6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M0 = oo6.M0(2131743063, null);
                                                String M02 = oo6.M0(2131748362, null);
                                                if (ob9Var.M == -1 && ob9Var.N == -1) {
                                                    r11 = false;
                                                }
                                                wodVar.c(M0, M02, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M03 = oo6.M0(2131743063, null);
                                            String M04 = oo6.M0(2131743061, null);
                                            if (ob9Var.M == -1 && ob9Var.N == -1) {
                                                r11 = false;
                                            }
                                            wodVar.c(M03, M04, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M05 = oo6.M0(2131743063, null);
                                        String M06 = oo6.M0(2131744922, null);
                                        if (ob9Var.M == -1 && ob9Var.N == -1) {
                                            r11 = false;
                                        }
                                        wodVar.c(M05, M06, false, r11);
                                        break;
                                    }
                                } else {
                                    String M07 = oo6.M0(2131743063, null);
                                    String M08 = oo6.M0(2131743062, null);
                                    if (ob9Var.M == -1 && ob9Var.N == -1) {
                                        r11 = false;
                                    }
                                    wodVar.c(M07, M08, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(w50.i("ringtone_", p), oo6.M0(2131751522, null));
                            if (string.equals("NoSound")) {
                                string = oo6.M0(2131747720, null);
                            }
                            wodVar.c(oo6.M0(2131742686, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(w50.i("sound_", p), oo6.M0(2131744807, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = ob9Var.getMediaDataController().D0.c(j3);
                            string2 = c == null ? oo6.M0(2131751602, null) : h58.o0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = oo6.M0(2131747720, null);
                        } else if (string2.equals("Default")) {
                            string2 = oo6.M0(2131744807, null);
                        }
                        wodVar.c(oo6.M0(2131744810, null), string2, false, true);
                        break;
                    }
                } else {
                    wodVar.b(oo6.M0(2131745665, null), false);
                    hrd.X(wodVar.getTextView(), fqd.k7, bqdVar);
                    break;
                }
                break;
            case 2:
                ond ondVar = (ond) view;
                ondVar.setFixedSize(0);
                if (i != ob9Var.S) {
                    if (i != ob9Var.a0) {
                        if (i != ob9Var.O) {
                            if (i == ob9Var.X) {
                                ondVar.setText(oo6.M0(2131742689, null));
                                break;
                            }
                        } else if (ob9Var.N != -1) {
                            ondVar.setText(oo6.M0(2131746435, null));
                            break;
                        } else {
                            ondVar.setText("");
                            break;
                        }
                    } else {
                        ondVar.setText(oo6.M0(2131747467, null));
                        break;
                    }
                } else {
                    ondVar.setText(oo6.M0(2131746202, null));
                    break;
                }
                break;
            case 3:
                end endVar = (end) view;
                String p2 = o48.p(j2, j, false);
                i3 = ((e) ob9Var).currentAccount;
                SharedPreferences sharedPreferences2 = wp7.w1(i3).c4;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? cz6.g("color_", p2, sharedPreferences2, -16776961) : cm3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (end.f[i9] == g6) {
                            g6 = end.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                endVar.b(g6, oo6.M0(2131747468, null), false);
                break;
            case 4:
                xi9 xi9Var = (xi9) view;
                i4 = ((e) ob9Var).currentAccount;
                SharedPreferences sharedPreferences3 = wp7.w1(i4).c4;
                int g7 = cz6.g("popup_", o48.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(cm3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != ob9Var.Q) {
                    if (i == ob9Var.R) {
                        xi9Var.c(oo6.M0(2131746664, null), g7 == 2, false);
                        xi9Var.setTag(2);
                        break;
                    }
                } else {
                    xi9Var.c(oo6.M0(2131746663, null), g7 == 1, true);
                    xi9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                wde wdeVar = (wde) view;
                if (cm3.D(j2)) {
                    i6 = ((e) ob9Var).currentAccount;
                    O0 = wp7.w1(i6).b2(Long.valueOf(j2));
                } else {
                    i5 = ((e) ob9Var).currentAccount;
                    O0 = wp7.w1(i5).O0(Long.valueOf(-j2));
                }
                wdeVar.a(null, O0);
                break;
            case 6:
                iua iuaVar = (iua) view;
                boolean z = i > 0;
                r11 = i < ob9Var.d0 - 1;
                if (iuaVar.c != z || iuaVar.d != r11) {
                    iuaVar.c = z;
                    iuaVar.d = r11;
                    int i10 = iuaVar.b;
                    if (i10 != 0) {
                        iuaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        iuaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                cnd cndVar = (cnd) view;
                i7 = ((e) ob9Var).currentAccount;
                SharedPreferences sharedPreferences4 = wp7.w1(i7).c4;
                if (i != ob9Var.I) {
                    if (i != ob9Var.J) {
                        if (i == ob9Var.T) {
                            String i11 = w50.i("stories_", o48.p(j2, j, false));
                            if (ob9Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            cndVar.f(oo6.M0(2131744197, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = o48.p(j2, j, false);
                        cndVar.f(oo6.M0(2131748176, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    cndVar.f(oo6.M0(2131747489, null), ob9Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View mr5Var;
        bqd bqdVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                mr5Var = new mr5(context, bqdVar);
                hrd.h(fqd.X5, bqdVar, mr5Var);
                break;
            case 1:
                mr5Var = new wod(0, bqdVar, context);
                hrd.h(fqd.X5, bqdVar, mr5Var);
                break;
            case 2:
                mr5Var = new ond(context, bqdVar);
                break;
            case 3:
                mr5Var = new end(context, bqdVar);
                hrd.h(fqd.X5, bqdVar, mr5Var);
                break;
            case 4:
                mr5Var = new xi9(context, bqdVar);
                hrd.h(fqd.X5, bqdVar, mr5Var);
                break;
            case 5:
                mr5Var = new wde(context, bqdVar);
                hrd.h(fqd.X5, bqdVar, mr5Var);
                break;
            case 6:
                mr5Var = new iua(context, (dd9) null);
                break;
            default:
                mr5Var = new cnd(context, bqdVar);
                hrd.h(fqd.X5, bqdVar, mr5Var);
                break;
        }
        return cz6.h(mr5Var, mr5Var, -1, -2);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        int i = qo9Var.f;
        View view = qo9Var.a;
        ob9 ob9Var = this.d;
        if (i == 0) {
            ((mr5) view).a(null, ob9Var.r);
            return;
        }
        if (i == 1) {
            wod wodVar = (wod) view;
            if (qo9Var.b() == ob9Var.b0) {
                wodVar.a(null, true);
                return;
            } else {
                wodVar.a(null, ob9Var.r);
                return;
            }
        }
        if (i == 2) {
            ((ond) view).c(null, ob9Var.r);
            return;
        }
        if (i == 3) {
            ((end) view).a(null, ob9Var.r);
            return;
        }
        if (i == 4) {
            ((xi9) view).b(null, ob9Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        cnd cndVar = (cnd) view;
        if (qo9Var.b() == ob9Var.J) {
            cndVar.e(null, ob9Var.r);
        } else if (qo9Var.b() == ob9Var.T) {
            cndVar.e(null, ob9Var.r);
        } else {
            cndVar.e(null, true);
        }
    }
}
