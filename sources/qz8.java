// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qz8 extends tb9 {
    public final Context c;
    public final /* synthetic */ sz8 d;

    public qz8(sz8 sz8Var, Context context) {
        this.d = sz8Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int b = zc9Var.b();
        sz8 sz8Var = this.d;
        if (b == sz8Var.G) {
            return sz8Var.r;
        }
        if (zc9Var.b() == sz8Var.Y) {
            return true;
        }
        switch (zc9Var.f) {
        }
        return sz8Var.r;
    }

    @Override // cc9
    public final int b() {
        return this.d.a0;
    }

    @Override // cc9
    public final int d(int i) {
        sz8 sz8Var = this.d;
        if (i == sz8Var.x || i == sz8Var.M || i == sz8Var.V || i == sz8Var.R) {
            return 0;
        }
        if (i == sz8Var.H || i == sz8Var.I || i == sz8Var.K || i == sz8Var.J || i == sz8Var.S || i == sz8Var.T || i == sz8Var.Y) {
            return 1;
        }
        if (i == sz8Var.P || i == sz8Var.X || i == sz8Var.L || i == sz8Var.U) {
            return 2;
        }
        if (i == sz8Var.W) {
            return 3;
        }
        if (i == sz8Var.N || i == sz8Var.O) {
            return 4;
        }
        if (i == sz8Var.y) {
            return 5;
        }
        if (i == sz8Var.E || i == sz8Var.Z) {
            return 6;
        }
        return (i == sz8Var.F || i == sz8Var.G || i == sz8Var.Q) ? 7 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        sz8 sz8Var = this.d;
        atb atbVar = sz8Var.e;
        long j = sz8Var.h;
        long j2 = sz8Var.f;
        int i8 = zc9Var.f;
        View view = zc9Var.a;
        switch (i8) {
            case 0:
                li5 li5Var = (li5) view;
                if (i != sz8Var.x) {
                    if (i != sz8Var.M) {
                        if (i != sz8Var.V) {
                            if (i == sz8Var.R) {
                                li5Var.setText(ue6.M0(2131742918, null));
                                break;
                            }
                        } else {
                            li5Var.setText(ue6.M0(2131747618, null));
                            break;
                        }
                    } else {
                        li5Var.setText(ue6.M0(2131746353, null));
                        break;
                    }
                } else {
                    li5Var.setText(ue6.M0(2131750427, null));
                    break;
                }
                break;
            case 1:
                vrb vrbVar = (vrb) view;
                String p = pt7.p(j2, j, false);
                i2 = ((e) sz8Var).currentAccount;
                SharedPreferences sharedPreferences = fg7.s1(i2).X3;
                if (i != sz8Var.Y) {
                    cub.X(vrbVar.getTextView(), etb.G6, atbVar);
                    if (i != sz8Var.H) {
                        if (i != sz8Var.S) {
                            if (i != sz8Var.I) {
                                if (i != sz8Var.K) {
                                    if (i != sz8Var.J) {
                                        if (i == sz8Var.T) {
                                            int g = rw6.g("calls_vibrate_", p, sharedPreferences, 0);
                                            if (g != 0 && g != 4) {
                                                if (g != 1) {
                                                    if (g != 2) {
                                                        if (g == 3) {
                                                            vrbVar.c(ue6.M0(2131743256, null), ue6.M0(2131748466, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        vrbVar.c(ue6.M0(2131743256, null), ue6.M0(2131743254, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    vrbVar.c(ue6.M0(2131743256, null), ue6.M0(2131745081, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                vrbVar.c(ue6.M0(2131743256, null), ue6.M0(2131743255, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int g2 = rw6.g("smart_max_count_", p, sharedPreferences, 2);
                                        int g3 = rw6.g("smart_delay_", p, sharedPreferences, or7.J2);
                                        if (g2 != 0) {
                                            vrbVar.c(ue6.M0(2131745015, null), ue6.a0("SmartNotificationsInfo", null, 2131745013, Integer.valueOf(g2), ue6.G(g3 / 60, "Minutes", new Object[0])), false, sz8Var.K != -1);
                                            break;
                                        } else {
                                            vrbVar.c(ue6.M0(2131745015, null), ue6.M0(2131745014, null), false, sz8Var.K != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int g4 = rw6.g("priority_", p, sharedPreferences, 3);
                                    if (g4 != 0) {
                                        if (g4 != 1 && g4 != 2) {
                                            if (g4 != 3) {
                                                if (g4 != 4) {
                                                    if (g4 == 5) {
                                                        vrbVar.c(ue6.M0(2131747620, null), ue6.M0(2131747595, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    vrbVar.c(ue6.M0(2131747620, null), ue6.M0(2131747596, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                vrbVar.c(ue6.M0(2131747620, null), ue6.M0(2131747594, null), false, false);
                                                break;
                                            }
                                        } else {
                                            vrbVar.c(ue6.M0(2131747620, null), ue6.M0(2131747593, null), false, false);
                                            break;
                                        }
                                    } else {
                                        vrbVar.c(ue6.M0(2131747620, null), ue6.M0(2131747597, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int g5 = rw6.g("vibrate_", p, sharedPreferences, 0);
                                if (g5 != 0 && g5 != 4) {
                                    if (g5 != 1) {
                                        if (g5 != 2) {
                                            if (g5 == 3) {
                                                String M02 = ue6.M0(2131743256, null);
                                                String M03 = ue6.M0(2131748466, null);
                                                if (sz8Var.J == -1 && sz8Var.K == -1) {
                                                    r11 = false;
                                                }
                                                vrbVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = ue6.M0(2131743256, null);
                                            String M05 = ue6.M0(2131743254, null);
                                            if (sz8Var.J == -1 && sz8Var.K == -1) {
                                                r11 = false;
                                            }
                                            vrbVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = ue6.M0(2131743256, null);
                                        String M07 = ue6.M0(2131745081, null);
                                        if (sz8Var.J == -1 && sz8Var.K == -1) {
                                            r11 = false;
                                        }
                                        vrbVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = ue6.M0(2131743256, null);
                                    String M09 = ue6.M0(2131743255, null);
                                    if (sz8Var.J == -1 && sz8Var.K == -1) {
                                        r11 = false;
                                    }
                                    vrbVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(m00.i("ringtone_", p), ue6.M0(2131751556, null));
                            if (string.equals("NoSound")) {
                                string = ue6.M0(2131747869, null);
                            }
                            vrbVar.c(ue6.M0(2131742880, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(m00.i("sound_", p), ue6.M0(2131744995, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = sz8Var.getMediaDataController().A0.c(j3);
                            string2 = c == null ? ue6.M0(2131751636, null) : iu7.g0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = ue6.M0(2131747869, null);
                        } else if (string2.equals("Default")) {
                            string2 = ue6.M0(2131744995, null);
                        }
                        vrbVar.c(ue6.M0(2131744998, null), string2, false, true);
                        break;
                    }
                } else {
                    vrbVar.b(ue6.M0(2131745818, null), false);
                    cub.X(vrbVar.getTextView(), etb.q7, atbVar);
                    break;
                }
                break;
            case 2:
                nqb nqbVar = (nqb) view;
                nqbVar.setFixedSize(0);
                if (i != sz8Var.P) {
                    if (i != sz8Var.X) {
                        if (i != sz8Var.L) {
                            if (i == sz8Var.U) {
                                nqbVar.setText(ue6.M0(2131742883, null));
                                break;
                            }
                        } else if (sz8Var.K != -1) {
                            nqbVar.setText(ue6.M0(2131746585, null));
                            break;
                        } else {
                            nqbVar.setText("");
                            break;
                        }
                    } else {
                        nqbVar.setText(ue6.M0(2131747616, null));
                        break;
                    }
                } else {
                    nqbVar.setText(ue6.M0(2131746352, null));
                    break;
                }
                break;
            case 3:
                dqb dqbVar = (dqb) view;
                String p2 = pt7.p(j2, j, false);
                i3 = ((e) sz8Var).currentAccount;
                SharedPreferences sharedPreferences2 = fg7.s1(i3).X3;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int g6 = sharedPreferences2.contains(sb.toString()) ? rw6.g("color_", p2, sharedPreferences2, -16776961) : bh3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (dqb.f[i9] == g6) {
                            g6 = dqb.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                dqbVar.b(g6, ue6.M0(2131747617, null), false);
                break;
            case 4:
                a79 a79Var = (a79) view;
                i4 = ((e) sz8Var).currentAccount;
                SharedPreferences sharedPreferences3 = fg7.s1(i4).X3;
                int g7 = rw6.g("popup_", pt7.p(j2, j, false), sharedPreferences3, 0);
                if (g7 == 0) {
                    g7 = sharedPreferences3.getInt(bh3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != sz8Var.N) {
                    if (i == sz8Var.O) {
                        a79Var.c(ue6.M0(2131746814, null), g7 == 2, false);
                        a79Var.setTag(2);
                        break;
                    }
                } else {
                    a79Var.c(ue6.M0(2131746813, null), g7 == 1, true);
                    a79Var.setTag(1);
                    break;
                }
                break;
            case 5:
                zfc zfcVar = (zfc) view;
                if (bh3.D(j2)) {
                    i6 = ((e) sz8Var).currentAccount;
                    M0 = fg7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) sz8Var).currentAccount;
                    M0 = fg7.s1(i5).M0(Long.valueOf(-j2));
                }
                zfcVar.a(null, M0);
                break;
            case 6:
                pha phaVar = (pha) view;
                boolean z = i > 0;
                r11 = i < sz8Var.a0 - 1;
                if (phaVar.c != z || phaVar.d != r11) {
                    phaVar.c = z;
                    phaVar.d = r11;
                    int i10 = phaVar.b;
                    if (i10 != 0) {
                        phaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        phaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                bqb bqbVar = (bqb) view;
                i7 = ((e) sz8Var).currentAccount;
                SharedPreferences sharedPreferences4 = fg7.s1(i7).X3;
                if (i != sz8Var.F) {
                    if (i != sz8Var.G) {
                        if (i == sz8Var.Q) {
                            String i11 = m00.i("stories_", pt7.p(j2, j, false));
                            if (sz8Var.b0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            bqbVar.f(ue6.M0(2131744388, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = pt7.p(j2, j, false);
                        bqbVar.f(ue6.M0(2131748280, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    bqbVar.f(ue6.M0(2131747638, null), sz8Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View li5Var;
        atb atbVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                li5Var = new li5(context, atbVar);
                cub.h(etb.d6, atbVar, li5Var);
                break;
            case 1:
                li5Var = new vrb(0, atbVar, context);
                cub.h(etb.d6, atbVar, li5Var);
                break;
            case 2:
                li5Var = new nqb(context, atbVar);
                break;
            case 3:
                li5Var = new dqb(context, atbVar);
                cub.h(etb.d6, atbVar, li5Var);
                break;
            case 4:
                li5Var = new a79(context, atbVar);
                cub.h(etb.d6, atbVar, li5Var);
                break;
            case 5:
                li5Var = new zfc(context, atbVar);
                cub.h(etb.d6, atbVar, li5Var);
                break;
            case 6:
                li5Var = new pha(context, (nm9) null);
                break;
            default:
                li5Var = new bqb(context, atbVar);
                cub.h(etb.d6, atbVar, li5Var);
                break;
        }
        return rw6.h(li5Var, li5Var, -1, -2);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        int i = zc9Var.f;
        View view = zc9Var.a;
        sz8 sz8Var = this.d;
        if (i == 0) {
            ((li5) view).a(null, sz8Var.r);
            return;
        }
        if (i == 1) {
            vrb vrbVar = (vrb) view;
            if (zc9Var.b() == sz8Var.Y) {
                vrbVar.a(null, true);
                return;
            } else {
                vrbVar.a(null, sz8Var.r);
                return;
            }
        }
        if (i == 2) {
            ((nqb) view).c(null, sz8Var.r);
            return;
        }
        if (i == 3) {
            ((dqb) view).a(null, sz8Var.r);
            return;
        }
        if (i == 4) {
            ((a79) view).b(null, sz8Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        bqb bqbVar = (bqb) view;
        if (zc9Var.b() == sz8Var.G) {
            bqbVar.e(null, sz8Var.r);
        } else if (zc9Var.b() == sz8Var.Q) {
            bqbVar.e(null, sz8Var.r);
        } else {
            bqbVar.e(null, true);
        }
    }
}
