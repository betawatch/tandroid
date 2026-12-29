// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h59 extends bh9 {
    public final Context c;
    public final /* synthetic */ j59 d;

    public h59(j59 j59Var, Context context) {
        this.d = j59Var;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int b = ci9Var.b();
        j59 j59Var = this.d;
        if (b == j59Var.J) {
            return j59Var.r;
        }
        if (ci9Var.b() == j59Var.b0) {
            return true;
        }
        switch (ci9Var.f) {
        }
        return j59Var.r;
    }

    @Override // gh9
    public final int b() {
        return this.d.d0;
    }

    @Override // gh9
    public final int d(int i) {
        j59 j59Var = this.d;
        if (i == j59Var.x || i == j59Var.P || i == j59Var.Y || i == j59Var.U) {
            return 0;
        }
        if (i == j59Var.K || i == j59Var.L || i == j59Var.N || i == j59Var.M || i == j59Var.V || i == j59Var.W || i == j59Var.b0) {
            return 1;
        }
        if (i == j59Var.S || i == j59Var.a0 || i == j59Var.O || i == j59Var.X) {
            return 2;
        }
        if (i == j59Var.Z) {
            return 3;
        }
        if (i == j59Var.Q || i == j59Var.R) {
            return 4;
        }
        if (i == j59Var.y) {
            return 5;
        }
        if (i == j59Var.H || i == j59Var.c0) {
            return 6;
        }
        return (i == j59Var.I || i == j59Var.J || i == j59Var.T) ? 7 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject O0;
        int i6;
        int i7;
        j59 j59Var = this.d;
        ule uleVar = j59Var.e;
        long j = j59Var.h;
        long j2 = j59Var.f;
        int i8 = ci9Var.f;
        View view = ci9Var.a;
        switch (i8) {
            case 0:
                bm5 bm5Var = (bm5) view;
                if (i != j59Var.x) {
                    if (i != j59Var.P) {
                        if (i != j59Var.Y) {
                            if (i == j59Var.U) {
                                bm5Var.setText(fj6.M0(2131742689, null));
                                break;
                            }
                        } else {
                            bm5Var.setText(fj6.M0(2131747436, null));
                            break;
                        }
                    } else {
                        bm5Var.setText(fj6.M0(2131746170, null));
                        break;
                    }
                } else {
                    bm5Var.setText(fj6.M0(2131750354, null));
                    break;
                }
                break;
            case 1:
                nke nkeVar = (nke) view;
                String p = dz7.p(j2, j, false);
                i2 = ((e) j59Var).currentAccount;
                SharedPreferences sharedPreferences = mk7.w1(i2).c4;
                if (i != j59Var.b0) {
                    ane.X(nkeVar.getTextView(), yle.A6, uleVar);
                    if (i != j59Var.K) {
                        if (i != j59Var.V) {
                            if (i != j59Var.L) {
                                if (i != j59Var.N) {
                                    if (i != j59Var.M) {
                                        if (i == j59Var.W) {
                                            int h = zt6.h("calls_vibrate_", p, sharedPreferences, 0);
                                            if (h != 0 && h != 4) {
                                                if (h != 1) {
                                                    if (h != 2) {
                                                        if (h == 3) {
                                                            nkeVar.c(fj6.M0(2131743029, null), fj6.M0(2131748329, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        nkeVar.c(fj6.M0(2131743029, null), fj6.M0(2131743027, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    nkeVar.c(fj6.M0(2131743029, null), fj6.M0(2131744889, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                nkeVar.c(fj6.M0(2131743029, null), fj6.M0(2131743028, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int h2 = zt6.h("smart_max_count_", p, sharedPreferences, 2);
                                        int h3 = zt6.h("smart_delay_", p, sharedPreferences, ex7.J2);
                                        if (h2 != 0) {
                                            nkeVar.c(fj6.M0(2131744794, null), fj6.a0("SmartNotificationsInfo", null, 2131744792, Integer.valueOf(h2), fj6.G(h3 / 60, "Minutes", new Object[0])), false, j59Var.N != -1);
                                            break;
                                        } else {
                                            nkeVar.c(fj6.M0(2131744794, null), fj6.M0(2131744793, null), false, j59Var.N != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int h4 = zt6.h("priority_", p, sharedPreferences, 3);
                                    if (h4 != 0) {
                                        if (h4 != 1 && h4 != 2) {
                                            if (h4 != 3) {
                                                if (h4 != 4) {
                                                    if (h4 == 5) {
                                                        nkeVar.c(fj6.M0(2131747438, null), fj6.M0(2131747413, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    nkeVar.c(fj6.M0(2131747438, null), fj6.M0(2131747414, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                nkeVar.c(fj6.M0(2131747438, null), fj6.M0(2131747412, null), false, false);
                                                break;
                                            }
                                        } else {
                                            nkeVar.c(fj6.M0(2131747438, null), fj6.M0(2131747411, null), false, false);
                                            break;
                                        }
                                    } else {
                                        nkeVar.c(fj6.M0(2131747438, null), fj6.M0(2131747415, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int h5 = zt6.h("vibrate_", p, sharedPreferences, 0);
                                if (h5 != 0 && h5 != 4) {
                                    if (h5 != 1) {
                                        if (h5 != 2) {
                                            if (h5 == 3) {
                                                String M0 = fj6.M0(2131743029, null);
                                                String M02 = fj6.M0(2131748329, null);
                                                if (j59Var.M == -1 && j59Var.N == -1) {
                                                    r11 = false;
                                                }
                                                nkeVar.c(M0, M02, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M03 = fj6.M0(2131743029, null);
                                            String M04 = fj6.M0(2131743027, null);
                                            if (j59Var.M == -1 && j59Var.N == -1) {
                                                r11 = false;
                                            }
                                            nkeVar.c(M03, M04, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M05 = fj6.M0(2131743029, null);
                                        String M06 = fj6.M0(2131744889, null);
                                        if (j59Var.M == -1 && j59Var.N == -1) {
                                            r11 = false;
                                        }
                                        nkeVar.c(M05, M06, false, r11);
                                        break;
                                    }
                                } else {
                                    String M07 = fj6.M0(2131743029, null);
                                    String M08 = fj6.M0(2131743028, null);
                                    if (j59Var.M == -1 && j59Var.N == -1) {
                                        r11 = false;
                                    }
                                    nkeVar.c(M07, M08, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(h50.i("ringtone_", p), fj6.M0(2131751522, null));
                            if (string.equals("NoSound")) {
                                string = fj6.M0(2131747687, null);
                            }
                            nkeVar.c(fj6.M0(2131742651, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(h50.i("sound_", p), fj6.M0(2131744774, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = j59Var.getMediaDataController().D0.c(j3);
                            string2 = c == null ? fj6.M0(2131751602, null) : vz7.o0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = fj6.M0(2131747687, null);
                        } else if (string2.equals("Default")) {
                            string2 = fj6.M0(2131744774, null);
                        }
                        nkeVar.c(fj6.M0(2131744777, null), string2, false, true);
                        break;
                    }
                } else {
                    nkeVar.b(fj6.M0(2131745632, null), false);
                    ane.X(nkeVar.getTextView(), yle.k7, uleVar);
                    break;
                }
                break;
            case 2:
                fje fjeVar = (fje) view;
                fjeVar.setFixedSize(0);
                if (i != j59Var.S) {
                    if (i != j59Var.a0) {
                        if (i != j59Var.O) {
                            if (i == j59Var.X) {
                                fjeVar.setText(fj6.M0(2131742654, null));
                                break;
                            }
                        } else if (j59Var.N != -1) {
                            fjeVar.setText(fj6.M0(2131746402, null));
                            break;
                        } else {
                            fjeVar.setText("");
                            break;
                        }
                    } else {
                        fjeVar.setText(fj6.M0(2131747434, null));
                        break;
                    }
                } else {
                    fjeVar.setText(fj6.M0(2131746169, null));
                    break;
                }
                break;
            case 3:
                vie vieVar = (vie) view;
                String p2 = dz7.p(j2, j, false);
                i3 = ((e) j59Var).currentAccount;
                SharedPreferences sharedPreferences2 = mk7.w1(i3).c4;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int h6 = sharedPreferences2.contains(sb.toString()) ? zt6.h("color_", p2, sharedPreferences2, -16776961) : gj3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (vie.f[i9] == h6) {
                            h6 = vie.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                vieVar.b(h6, fj6.M0(2131747435, null), false);
                break;
            case 4:
                pc9 pc9Var = (pc9) view;
                i4 = ((e) j59Var).currentAccount;
                SharedPreferences sharedPreferences3 = mk7.w1(i4).c4;
                int h7 = zt6.h("popup_", dz7.p(j2, j, false), sharedPreferences3, 0);
                if (h7 == 0) {
                    h7 = sharedPreferences3.getInt(gj3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != j59Var.Q) {
                    if (i == j59Var.R) {
                        pc9Var.c(fj6.M0(2131746631, null), h7 == 2, false);
                        pc9Var.setTag(2);
                        break;
                    }
                } else {
                    pc9Var.c(fj6.M0(2131746630, null), h7 == 1, true);
                    pc9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                p9f p9fVar = (p9f) view;
                if (gj3.D(j2)) {
                    i6 = ((e) j59Var).currentAccount;
                    O0 = mk7.w1(i6).b2(Long.valueOf(j2));
                } else {
                    i5 = ((e) j59Var).currentAccount;
                    O0 = mk7.w1(i5).O0(Long.valueOf(-j2));
                }
                p9fVar.a(null, O0);
                break;
            case 6:
                tma tmaVar = (tma) view;
                boolean z = i > 0;
                r11 = i < j59Var.d0 - 1;
                if (tmaVar.c != z || tmaVar.d != r11) {
                    tmaVar.c = z;
                    tmaVar.d = r11;
                    int i10 = tmaVar.b;
                    if (i10 != 0) {
                        tmaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        tmaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                tie tieVar = (tie) view;
                i7 = ((e) j59Var).currentAccount;
                SharedPreferences sharedPreferences4 = mk7.w1(i7).c4;
                if (i != j59Var.I) {
                    if (i != j59Var.J) {
                        if (i == j59Var.T) {
                            String i11 = h50.i("stories_", dz7.p(j2, j, false));
                            if (j59Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            tieVar.f(fj6.M0(2131744164, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = dz7.p(j2, j, false);
                        tieVar.f(fj6.M0(2131748143, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    tieVar.f(fj6.M0(2131747456, null), j59Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View bm5Var;
        ule uleVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                bm5Var = new bm5(context, uleVar);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
            case 1:
                bm5Var = new nke(0, uleVar, context);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
            case 2:
                bm5Var = new fje(context, uleVar);
                break;
            case 3:
                bm5Var = new vie(context, uleVar);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
            case 4:
                bm5Var = new pc9(context, uleVar);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
            case 5:
                bm5Var = new p9f(context, uleVar);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
            case 6:
                bm5Var = new tma(context, (y69) null);
                break;
            default:
                bm5Var = new tie(context, uleVar);
                ane.h(yle.X5, uleVar, bm5Var);
                break;
        }
        return zt6.i(bm5Var, bm5Var, -1, -2);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        int i = ci9Var.f;
        View view = ci9Var.a;
        j59 j59Var = this.d;
        if (i == 0) {
            ((bm5) view).a(null, j59Var.r);
            return;
        }
        if (i == 1) {
            nke nkeVar = (nke) view;
            if (ci9Var.b() == j59Var.b0) {
                nkeVar.a(null, true);
                return;
            } else {
                nkeVar.a(null, j59Var.r);
                return;
            }
        }
        if (i == 2) {
            ((fje) view).c(null, j59Var.r);
            return;
        }
        if (i == 3) {
            ((vie) view).a(null, j59Var.r);
            return;
        }
        if (i == 4) {
            ((pc9) view).b(null, j59Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        tie tieVar = (tie) view;
        if (ci9Var.b() == j59Var.J) {
            tieVar.e(null, j59Var.r);
        } else if (ci9Var.b() == j59Var.T) {
            tieVar.e(null, j59Var.r);
        } else {
            tieVar.e(null, true);
        }
    }
}
