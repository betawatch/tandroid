// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p39 extends jf9 {
    public final Context c;
    public final /* synthetic */ r39 d;

    public p39(r39 r39Var, Context context) {
        this.d = r39Var;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int b = kg9Var.b();
        r39 r39Var = this.d;
        if (b == r39Var.J) {
            return r39Var.r;
        }
        if (kg9Var.b() == r39Var.b0) {
            return true;
        }
        switch (kg9Var.f) {
        }
        return r39Var.r;
    }

    @Override // of9
    public final int b() {
        return this.d.d0;
    }

    @Override // of9
    public final int d(int i) {
        r39 r39Var = this.d;
        if (i == r39Var.x || i == r39Var.P || i == r39Var.Y || i == r39Var.U) {
            return 0;
        }
        if (i == r39Var.K || i == r39Var.L || i == r39Var.N || i == r39Var.M || i == r39Var.V || i == r39Var.W || i == r39Var.b0) {
            return 1;
        }
        if (i == r39Var.S || i == r39Var.a0 || i == r39Var.O || i == r39Var.X) {
            return 2;
        }
        if (i == r39Var.Z) {
            return 3;
        }
        if (i == r39Var.Q || i == r39Var.R) {
            return 4;
        }
        if (i == r39Var.y) {
            return 5;
        }
        if (i == r39Var.H || i == r39Var.c0) {
            return 6;
        }
        return (i == r39Var.I || i == r39Var.J || i == r39Var.T) ? 7 : 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject O0;
        int i6;
        int i7;
        r39 r39Var = this.d;
        wie wieVar = r39Var.e;
        long j = r39Var.h;
        long j2 = r39Var.f;
        int i8 = kg9Var.f;
        View view = kg9Var.a;
        switch (i8) {
            case 0:
                zl5 zl5Var = (zl5) view;
                if (i != r39Var.x) {
                    if (i != r39Var.P) {
                        if (i != r39Var.Y) {
                            if (i == r39Var.U) {
                                zl5Var.setText(ki6.M0(2131742724, null));
                                break;
                            }
                        } else {
                            zl5Var.setText(ki6.M0(2131747469, null));
                            break;
                        }
                    } else {
                        zl5Var.setText(ki6.M0(2131746203, null));
                        break;
                    }
                } else {
                    zl5Var.setText(ki6.M0(2131750354, null));
                    break;
                }
                break;
            case 1:
                rhe rheVar = (rhe) view;
                String p = xx7.p(j2, j, false);
                i2 = ((e) r39Var).currentAccount;
                SharedPreferences sharedPreferences = gj7.w1(i2).c4;
                if (i != r39Var.b0) {
                    cke.X(rheVar.getTextView(), aje.A6, wieVar);
                    if (i != r39Var.K) {
                        if (i != r39Var.V) {
                            if (i != r39Var.L) {
                                if (i != r39Var.N) {
                                    if (i != r39Var.M) {
                                        if (i == r39Var.W) {
                                            int h = ss6.h("calls_vibrate_", p, sharedPreferences, 0);
                                            if (h != 0 && h != 4) {
                                                if (h != 1) {
                                                    if (h != 2) {
                                                        if (h == 3) {
                                                            rheVar.c(ki6.M0(2131743063, null), ki6.M0(2131748362, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        rheVar.c(ki6.M0(2131743063, null), ki6.M0(2131743061, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    rheVar.c(ki6.M0(2131743063, null), ki6.M0(2131744922, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                rheVar.c(ki6.M0(2131743063, null), ki6.M0(2131743062, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int h2 = ss6.h("smart_max_count_", p, sharedPreferences, 2);
                                        int h3 = ss6.h("smart_delay_", p, sharedPreferences, yv7.J2);
                                        if (h2 != 0) {
                                            rheVar.c(ki6.M0(2131744827, null), ki6.a0("SmartNotificationsInfo", null, 2131744825, Integer.valueOf(h2), ki6.G(h3 / 60, "Minutes", new Object[0])), false, r39Var.N != -1);
                                            break;
                                        } else {
                                            rheVar.c(ki6.M0(2131744827, null), ki6.M0(2131744826, null), false, r39Var.N != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int h4 = ss6.h("priority_", p, sharedPreferences, 3);
                                    if (h4 != 0) {
                                        if (h4 != 1 && h4 != 2) {
                                            if (h4 != 3) {
                                                if (h4 != 4) {
                                                    if (h4 == 5) {
                                                        rheVar.c(ki6.M0(2131747471, null), ki6.M0(2131747446, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    rheVar.c(ki6.M0(2131747471, null), ki6.M0(2131747447, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                rheVar.c(ki6.M0(2131747471, null), ki6.M0(2131747445, null), false, false);
                                                break;
                                            }
                                        } else {
                                            rheVar.c(ki6.M0(2131747471, null), ki6.M0(2131747444, null), false, false);
                                            break;
                                        }
                                    } else {
                                        rheVar.c(ki6.M0(2131747471, null), ki6.M0(2131747448, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int h5 = ss6.h("vibrate_", p, sharedPreferences, 0);
                                if (h5 != 0 && h5 != 4) {
                                    if (h5 != 1) {
                                        if (h5 != 2) {
                                            if (h5 == 3) {
                                                String M0 = ki6.M0(2131743063, null);
                                                String M02 = ki6.M0(2131748362, null);
                                                if (r39Var.M == -1 && r39Var.N == -1) {
                                                    r11 = false;
                                                }
                                                rheVar.c(M0, M02, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M03 = ki6.M0(2131743063, null);
                                            String M04 = ki6.M0(2131743061, null);
                                            if (r39Var.M == -1 && r39Var.N == -1) {
                                                r11 = false;
                                            }
                                            rheVar.c(M03, M04, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M05 = ki6.M0(2131743063, null);
                                        String M06 = ki6.M0(2131744922, null);
                                        if (r39Var.M == -1 && r39Var.N == -1) {
                                            r11 = false;
                                        }
                                        rheVar.c(M05, M06, false, r11);
                                        break;
                                    }
                                } else {
                                    String M07 = ki6.M0(2131743063, null);
                                    String M08 = ki6.M0(2131743062, null);
                                    if (r39Var.M == -1 && r39Var.N == -1) {
                                        r11 = false;
                                    }
                                    rheVar.c(M07, M08, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(h50.i("ringtone_", p), ki6.M0(2131751522, null));
                            if (string.equals("NoSound")) {
                                string = ki6.M0(2131747720, null);
                            }
                            rheVar.c(ki6.M0(2131742686, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(h50.i("sound_", p), ki6.M0(2131744807, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = r39Var.getMediaDataController().D0.c(j3);
                            string2 = c == null ? ki6.M0(2131751602, null) : py7.o0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = ki6.M0(2131747720, null);
                        } else if (string2.equals("Default")) {
                            string2 = ki6.M0(2131744807, null);
                        }
                        rheVar.c(ki6.M0(2131744810, null), string2, false, true);
                        break;
                    }
                } else {
                    rheVar.b(ki6.M0(2131745665, null), false);
                    cke.X(rheVar.getTextView(), aje.k7, wieVar);
                    break;
                }
                break;
            case 2:
                jge jgeVar = (jge) view;
                jgeVar.setFixedSize(0);
                if (i != r39Var.S) {
                    if (i != r39Var.a0) {
                        if (i != r39Var.O) {
                            if (i == r39Var.X) {
                                jgeVar.setText(ki6.M0(2131742689, null));
                                break;
                            }
                        } else if (r39Var.N != -1) {
                            jgeVar.setText(ki6.M0(2131746435, null));
                            break;
                        } else {
                            jgeVar.setText("");
                            break;
                        }
                    } else {
                        jgeVar.setText(ki6.M0(2131747467, null));
                        break;
                    }
                } else {
                    jgeVar.setText(ki6.M0(2131746202, null));
                    break;
                }
                break;
            case 3:
                zfe zfeVar = (zfe) view;
                String p2 = xx7.p(j2, j, false);
                i3 = ((e) r39Var).currentAccount;
                SharedPreferences sharedPreferences2 = gj7.w1(i3).c4;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int h6 = sharedPreferences2.contains(sb.toString()) ? ss6.h("color_", p2, sharedPreferences2, -16776961) : fj3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (zfe.f[i9] == h6) {
                            h6 = zfe.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                zfeVar.b(h6, ki6.M0(2131747468, null), false);
                break;
            case 4:
                wa9 wa9Var = (wa9) view;
                i4 = ((e) r39Var).currentAccount;
                SharedPreferences sharedPreferences3 = gj7.w1(i4).c4;
                int h7 = ss6.h("popup_", xx7.p(j2, j, false), sharedPreferences3, 0);
                if (h7 == 0) {
                    h7 = sharedPreferences3.getInt(fj3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != r39Var.Q) {
                    if (i == r39Var.R) {
                        wa9Var.c(ki6.M0(2131746664, null), h7 == 2, false);
                        wa9Var.setTag(2);
                        break;
                    }
                } else {
                    wa9Var.c(ki6.M0(2131746663, null), h7 == 1, true);
                    wa9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                x5f x5fVar = (x5f) view;
                if (fj3.D(j2)) {
                    i6 = ((e) r39Var).currentAccount;
                    O0 = gj7.w1(i6).b2(Long.valueOf(j2));
                } else {
                    i5 = ((e) r39Var).currentAccount;
                    O0 = gj7.w1(i5).O0(Long.valueOf(-j2));
                }
                x5fVar.a(null, O0);
                break;
            case 6:
                yka ykaVar = (yka) view;
                boolean z = i > 0;
                r11 = i < r39Var.d0 - 1;
                if (ykaVar.c != z || ykaVar.d != r11) {
                    ykaVar.c = z;
                    ykaVar.d = r11;
                    int i10 = ykaVar.b;
                    if (i10 != 0) {
                        ykaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        ykaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                xfe xfeVar = (xfe) view;
                i7 = ((e) r39Var).currentAccount;
                SharedPreferences sharedPreferences4 = gj7.w1(i7).c4;
                if (i != r39Var.I) {
                    if (i != r39Var.J) {
                        if (i == r39Var.T) {
                            String i11 = h50.i("stories_", xx7.p(j2, j, false));
                            if (r39Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            xfeVar.f(ki6.M0(2131744197, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = xx7.p(j2, j, false);
                        xfeVar.f(ki6.M0(2131748176, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    xfeVar.f(ki6.M0(2131747489, null), r39Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View zl5Var;
        wie wieVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                zl5Var = new zl5(context, wieVar);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
            case 1:
                zl5Var = new rhe(0, wieVar, context);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
            case 2:
                zl5Var = new jge(context, wieVar);
                break;
            case 3:
                zl5Var = new zfe(context, wieVar);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
            case 4:
                zl5Var = new wa9(context, wieVar);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
            case 5:
                zl5Var = new x5f(context, wieVar);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
            case 6:
                zl5Var = new yka(context, (g59) null);
                break;
            default:
                zl5Var = new xfe(context, wieVar);
                cke.h(aje.X5, wieVar, zl5Var);
                break;
        }
        return ss6.i(zl5Var, zl5Var, -1, -2);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        int i = kg9Var.f;
        View view = kg9Var.a;
        r39 r39Var = this.d;
        if (i == 0) {
            ((zl5) view).a(null, r39Var.r);
            return;
        }
        if (i == 1) {
            rhe rheVar = (rhe) view;
            if (kg9Var.b() == r39Var.b0) {
                rheVar.a(null, true);
                return;
            } else {
                rheVar.a(null, r39Var.r);
                return;
            }
        }
        if (i == 2) {
            ((jge) view).c(null, r39Var.r);
            return;
        }
        if (i == 3) {
            ((zfe) view).a(null, r39Var.r);
            return;
        }
        if (i == 4) {
            ((wa9) view).b(null, r39Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        xfe xfeVar = (xfe) view;
        if (kg9Var.b() == r39Var.J) {
            xfeVar.e(null, r39Var.r);
        } else if (kg9Var.b() == r39Var.T) {
            xfeVar.e(null, r39Var.r);
        } else {
            xfeVar.e(null, true);
        }
    }
}
