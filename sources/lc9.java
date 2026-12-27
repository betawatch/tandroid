// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lc9 extends no9 {
    public final Context c;
    public final /* synthetic */ nc9 d;

    public lc9(nc9 nc9Var, Context context) {
        this.d = nc9Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int b = pp9Var.b();
        nc9 nc9Var = this.d;
        if (b == nc9Var.J) {
            return nc9Var.r;
        }
        if (pp9Var.b() == nc9Var.b0) {
            return true;
        }
        switch (pp9Var.f) {
        }
        return nc9Var.r;
    }

    @Override // to9
    public final int b() {
        return this.d.d0;
    }

    @Override // to9
    public final int d(int i) {
        nc9 nc9Var = this.d;
        if (i == nc9Var.x || i == nc9Var.P || i == nc9Var.Y || i == nc9Var.U) {
            return 0;
        }
        if (i == nc9Var.K || i == nc9Var.L || i == nc9Var.N || i == nc9Var.M || i == nc9Var.V || i == nc9Var.W || i == nc9Var.b0) {
            return 1;
        }
        if (i == nc9Var.S || i == nc9Var.a0 || i == nc9Var.O || i == nc9Var.X) {
            return 2;
        }
        if (i == nc9Var.Z) {
            return 3;
        }
        if (i == nc9Var.Q || i == nc9Var.R) {
            return 4;
        }
        if (i == nc9Var.y) {
            return 5;
        }
        if (i == nc9Var.H || i == nc9Var.c0) {
            return 6;
        }
        return (i == nc9Var.I || i == nc9Var.J || i == nc9Var.T) ? 7 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject O0;
        int i6;
        int i7;
        nc9 nc9Var = this.d;
        krd krdVar = nc9Var.e;
        long j = nc9Var.h;
        long j2 = nc9Var.f;
        int i8 = pp9Var.f;
        View view = pp9Var.a;
        switch (i8) {
            case 0:
                or5 or5Var = (or5) view;
                if (i != nc9Var.x) {
                    if (i != nc9Var.P) {
                        if (i != nc9Var.Y) {
                            if (i == nc9Var.U) {
                                or5Var.setText(qo6.M0(2131742724, null));
                                break;
                            }
                        } else {
                            or5Var.setText(qo6.M0(2131747469, null));
                            break;
                        }
                    } else {
                        or5Var.setText(qo6.M0(2131746203, null));
                        break;
                    }
                } else {
                    or5Var.setText(qo6.M0(2131750354, null));
                    break;
                }
                break;
            case 1:
                fqd fqdVar = (fqd) view;
                String p = c58.p(j2, j, false);
                i2 = ((e) nc9Var).currentAccount;
                SharedPreferences sharedPreferences = kq7.w1(i2).c4;
                if (i != nc9Var.b0) {
                    qsd.X(fqdVar.getTextView(), ord.A6, krdVar);
                    if (i != nc9Var.K) {
                        if (i != nc9Var.V) {
                            if (i != nc9Var.L) {
                                if (i != nc9Var.N) {
                                    if (i != nc9Var.M) {
                                        if (i == nc9Var.W) {
                                            int g = qz6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            fqdVar.c(qo6.M0(2131743063, null), qo6.M0(2131748362, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        fqdVar.c(qo6.M0(2131743063, null), qo6.M0(2131743061, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    fqdVar.c(qo6.M0(2131743063, null), qo6.M0(2131744922, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                fqdVar.c(qo6.M0(2131743063, null), qo6.M0(2131743062, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = qz6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = qz6.g("smart_delay_", p, sharedPreferences, e38.J2);
                                        if (g2 != 0) {
                                            fqdVar.c(qo6.M0(2131744827, null), qo6.a0("SmartNotificationsInfo", null, 2131744825, Integer.valueOf(g2), qo6.G(g3 / 60, "Minutes", new Object[0])), false, nc9Var.N != -1);
                                            break;
                                        } else {
                                            fqdVar.c(qo6.M0(2131744827, null), qo6.M0(2131744826, null), false, nc9Var.N != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = qz6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        fqdVar.c(qo6.M0(2131747471, null), qo6.M0(2131747446, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    fqdVar.c(qo6.M0(2131747471, null), qo6.M0(2131747447, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                fqdVar.c(qo6.M0(2131747471, null), qo6.M0(2131747445, null), false, false);
                                                break;
                                            }
                                        } else {
                                            fqdVar.c(qo6.M0(2131747471, null), qo6.M0(2131747444, null), false, false);
                                            break;
                                        }
                                    } else {
                                        fqdVar.c(qo6.M0(2131747471, null), qo6.M0(2131747448, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = qz6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M0 = qo6.M0(2131743063, null);
                                                String M02 = qo6.M0(2131748362, null);
                                                if (nc9Var.M == -1 && nc9Var.N == -1) {
                                                    r11 = false;
                                                }
                                                fqdVar.c(M0, M02, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M03 = qo6.M0(2131743063, null);
                                            String M04 = qo6.M0(2131743061, null);
                                            if (nc9Var.M == -1 && nc9Var.N == -1) {
                                                r11 = false;
                                            }
                                            fqdVar.c(M03, M04, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M05 = qo6.M0(2131743063, null);
                                        String M06 = qo6.M0(2131744922, null);
                                        if (nc9Var.M == -1 && nc9Var.N == -1) {
                                            r11 = false;
                                        }
                                        fqdVar.c(M05, M06, false, r11);
                                        break;
                                    }
                                } else {
                                    String M07 = qo6.M0(2131743063, null);
                                    String M08 = qo6.M0(2131743062, null);
                                    if (nc9Var.M == -1 && nc9Var.N == -1) {
                                        r11 = false;
                                    }
                                    fqdVar.c(M07, M08, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(w50.i("ringtone_", p), qo6.M0(2131751522, null));
                            if (string.equals("NoSound")) {
                                string = qo6.M0(2131747720, null);
                            }
                            fqdVar.c(qo6.M0(2131742686, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(w50.i("sound_", p), qo6.M0(2131744807, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = nc9Var.getMediaDataController().D0.c(j3);
                            string2 = c == null ? qo6.M0(2131751602, null) : v58.o0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = qo6.M0(2131747720, null);
                        } else if (string2.equals("Default")) {
                            string2 = qo6.M0(2131744807, null);
                        }
                        fqdVar.c(qo6.M0(2131744810, null), string2, false, true);
                        break;
                    }
                } else {
                    fqdVar.b(qo6.M0(2131745665, null), false);
                    qsd.X(fqdVar.getTextView(), ord.k7, krdVar);
                    break;
                }
                break;
            case 2:
                xod xodVar = (xod) view;
                xodVar.setFixedSize(0);
                if (i != nc9Var.S) {
                    if (i != nc9Var.a0) {
                        if (i != nc9Var.O) {
                            if (i == nc9Var.X) {
                                xodVar.setText(qo6.M0(2131742689, null));
                                break;
                            }
                        } else if (nc9Var.N != -1) {
                            xodVar.setText(qo6.M0(2131746435, null));
                            break;
                        } else {
                            xodVar.setText("");
                            break;
                        }
                    } else {
                        xodVar.setText(qo6.M0(2131747467, null));
                        break;
                    }
                } else {
                    xodVar.setText(qo6.M0(2131746202, null));
                    break;
                }
                break;
            case 3:
                nod nodVar = (nod) view;
                String p2 = c58.p(j2, j, false);
                i3 = ((e) nc9Var).currentAccount;
                SharedPreferences sharedPreferences2 = kq7.w1(i3).c4;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? qz6.g("color_", p2, sharedPreferences2, -16776961) : dm3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (nod.f[i9] == g6) {
                            g6 = nod.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                nodVar.b(g6, qo6.M0(2131747468, null), false);
                break;
            case 4:
                xj9 xj9Var = (xj9) view;
                i4 = ((e) nc9Var).currentAccount;
                SharedPreferences sharedPreferences3 = kq7.w1(i4).c4;
                int g7 = qz6.g("popup_", c58.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(dm3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != nc9Var.Q) {
                    if (i == nc9Var.R) {
                        xj9Var.c(qo6.M0(2131746664, null), g7 == 2, false);
                        xj9Var.setTag(2);
                        break;
                    }
                } else {
                    xj9Var.c(qo6.M0(2131746663, null), g7 == 1, true);
                    xj9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                ife ifeVar = (ife) view;
                if (dm3.D(j2)) {
                    i6 = ((e) nc9Var).currentAccount;
                    O0 = kq7.w1(i6).b2(Long.valueOf(j2));
                } else {
                    i5 = ((e) nc9Var).currentAccount;
                    O0 = kq7.w1(i5).O0(Long.valueOf(-j2));
                }
                ifeVar.a(null, O0);
                break;
            case 6:
                iva ivaVar = (iva) view;
                boolean z = i > 0;
                r11 = i < nc9Var.d0 - 1;
                if (ivaVar.c != z || ivaVar.d != r11) {
                    ivaVar.c = z;
                    ivaVar.d = r11;
                    int i10 = ivaVar.b;
                    if (i10 != 0) {
                        ivaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        ivaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                lod lodVar = (lod) view;
                i7 = ((e) nc9Var).currentAccount;
                SharedPreferences sharedPreferences4 = kq7.w1(i7).c4;
                if (i != nc9Var.I) {
                    if (i != nc9Var.J) {
                        if (i == nc9Var.T) {
                            String i11 = w50.i("stories_", c58.p(j2, j, false));
                            if (nc9Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            lodVar.f(qo6.M0(2131744197, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = c58.p(j2, j, false);
                        lodVar.f(qo6.M0(2131748176, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    lodVar.f(qo6.M0(2131747489, null), nc9Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View or5Var;
        krd krdVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                or5Var = new or5(context, krdVar);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
            case 1:
                or5Var = new fqd(0, krdVar, context);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
            case 2:
                or5Var = new xod(context, krdVar);
                break;
            case 3:
                or5Var = new nod(context, krdVar);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
            case 4:
                or5Var = new xj9(context, krdVar);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
            case 5:
                or5Var = new ife(context, krdVar);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
            case 6:
                or5Var = new iva(context, (de9) null);
                break;
            default:
                or5Var = new lod(context, krdVar);
                qsd.h(ord.X5, krdVar, or5Var);
                break;
        }
        return qz6.h(or5Var, or5Var, -1, -2);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        int i = pp9Var.f;
        View view = pp9Var.a;
        nc9 nc9Var = this.d;
        if (i == 0) {
            ((or5) view).a(null, nc9Var.r);
            return;
        }
        if (i == 1) {
            fqd fqdVar = (fqd) view;
            if (pp9Var.b() == nc9Var.b0) {
                fqdVar.a(null, true);
                return;
            } else {
                fqdVar.a(null, nc9Var.r);
                return;
            }
        }
        if (i == 2) {
            ((xod) view).c(null, nc9Var.r);
            return;
        }
        if (i == 3) {
            ((nod) view).a(null, nc9Var.r);
            return;
        }
        if (i == 4) {
            ((xj9) view).b(null, nc9Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        lod lodVar = (lod) view;
        if (pp9Var.b() == nc9Var.J) {
            lodVar.e(null, nc9Var.r);
        } else if (pp9Var.b() == nc9Var.T) {
            lodVar.e(null, nc9Var.r);
        } else {
            lodVar.e(null, true);
        }
    }
}
