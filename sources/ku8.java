// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ku8 extends be9 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public ku8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = ef9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.d0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!nx2.r(i7).t(3)) {
                return true;
            }
        }
        i = privacyControlActivity.currentPhotoForRestRow;
        if (b == i || b == privacyControlActivity.b0) {
            return true;
        }
        i2 = privacyControlActivity.photoForRestRow;
        if (b == i2) {
            return true;
        }
        i3 = privacyControlActivity.readRow;
        if (b == i3) {
            return true;
        }
        i4 = privacyControlActivity.showGiftIconRow;
        if (b == i4 || b == privacyControlActivity.g0 || b == privacyControlActivity.p0 || b == privacyControlActivity.q0 || b == privacyControlActivity.r0 || b == privacyControlActivity.o0 || b == privacyControlActivity.n0) {
            return true;
        }
        if (privacyControlActivity.E == 12 && privacyControlActivity.y0()) {
            return false;
        }
        i5 = privacyControlActivity.nobodyRow;
        if (b == i5 || b == privacyControlActivity.Q || b == privacyControlActivity.i0) {
            return true;
        }
        i6 = privacyControlActivity.everybodyRow;
        return b == i6 || b == privacyControlActivity.V || b == privacyControlActivity.U;
    }

    public final int E(ArrayList arrayList) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            long longValue = ((Long) arrayList.get(i2)).longValue();
            if (longValue > 0) {
                i++;
            } else {
                TLRPC.Chat M0 = this.d.getMessagesController().M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i += M0.participants_count;
                }
            }
        }
        return i;
    }

    @Override // ie9
    public final int b() {
        return this.d.t0;
    }

    @Override // ie9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        PrivacyControlActivity privacyControlActivity = this.d;
        if (i == privacyControlActivity.U || i == privacyControlActivity.V || i == privacyControlActivity.d0 || i == privacyControlActivity.g0) {
            return 0;
        }
        if (i == privacyControlActivity.W || i == privacyControlActivity.R || i == privacyControlActivity.S || i == privacyControlActivity.l0 || i == privacyControlActivity.e0 || i == privacyControlActivity.b0 || i == privacyControlActivity.f0 || i == privacyControlActivity.h0) {
            return 1;
        }
        i2 = privacyControlActivity.setBirthdayRow;
        if (i == i2 || i == privacyControlActivity.m0 || i == privacyControlActivity.s0) {
            return 1;
        }
        if (i == privacyControlActivity.P || i == privacyControlActivity.j0 || i == privacyControlActivity.T || i == privacyControlActivity.c0 || i == privacyControlActivity.X) {
            return 2;
        }
        i3 = privacyControlActivity.giftTypesHeaderRow;
        if (i == i3) {
            return 2;
        }
        i4 = privacyControlActivity.everybodyRow;
        if (i == i4 || i == privacyControlActivity.Q) {
            return 3;
        }
        i5 = privacyControlActivity.nobodyRow;
        if (i == i5 || i == privacyControlActivity.i0 || i == privacyControlActivity.Y || i == privacyControlActivity.Z) {
            return 3;
        }
        if (i == privacyControlActivity.O) {
            return 4;
        }
        if (i == privacyControlActivity.a0) {
            return 5;
        }
        i6 = privacyControlActivity.photoForRestRow;
        if (i == i6) {
            return 6;
        }
        i7 = privacyControlActivity.currentPhotoForRestRow;
        if (i == i7) {
            return 7;
        }
        i8 = privacyControlActivity.readRow;
        if (i == i8) {
            return 8;
        }
        i9 = privacyControlActivity.showGiftIconRow;
        if (i == i9 || i == privacyControlActivity.p0 || i == privacyControlActivity.q0 || i == privacyControlActivity.r0 || i == privacyControlActivity.n0 || i == privacyControlActivity.o0) {
            return 8;
        }
        i10 = privacyControlActivity.priceRow;
        if (i == i10) {
            return 9;
        }
        return i == privacyControlActivity.k0 ? 10 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0237, code lost:
    
        if (r16.d.getUserConfig().p() == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x031d, code lost:
    
        if (r16.d.getUserConfig().p() == false) goto L166;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = ef9Var.f;
        final byte b = 1;
        r14 = 0;
        int i16 = 0;
        r14 = 0;
        int i17 = 0;
        r14 = 0;
        int i18 = 0;
        r14 = 0;
        int i19 = 0;
        r14 = 0;
        int i20 = 0;
        if (i15 == 0) {
            iub iubVar = (iub) ef9Var.a;
            qwb.X(iubVar.getTextView(), svb.G6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.U) {
                String G = privacyControlActivity.I.size() != 0 ? fg6.G(E(this.d.I), "Users", new Object[0]) : fg6.M0(2131751119, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.F[privacyControlActivity2.K == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.I;
                    G = (arrayList == null || arrayList.isEmpty()) ? fg6.a0(null, null, 2131746457, new Object[0]) : fg6.a0(null, null, 2131746456, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.E != 10) {
                    boolean[] zArr = privacyControlActivity3.G;
                    byte b2 = privacyControlActivity3.K;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.I;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? fg6.a0(null, null, 2131746444, new Object[0]) : fg6.a0(null, null, 2131746443, G);
                    }
                }
                int i21 = this.d.E;
                if (i21 == 10) {
                    iubVar.c(fg6.M0(2131746426, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    iubVar.c(fg6.M0(2131754253, null), G, false, this.d.V != -1);
                } else {
                    iubVar.c(fg6.M0(2131754254, null), G, false, this.d.V != -1);
                }
                if (this.d.E == 12) {
                    iubVar.setEnabled(!r0.y0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.V) {
                if (i == privacyControlActivity.d0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    iubVar.c(fg6.M0(2131746476, null), nx2.r(i2).t(3) ? fg6.M0(2131748523, null) : PrivacySettingsActivity.A0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.g0) {
                        iubVar.b(fg6.M0(privacyControlActivity.getUserConfig().p() ? 2131746490 : 2131746491, null), false);
                        qwb.X(iubVar.getTextView(), svb.n6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.J.size() != 0 ? fg6.G(E(this.d.J), "Users", new Object[0]) : fg6.M0(2131751119, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.G;
            byte b3 = privacyControlActivity4.K;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.J;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? fg6.a0(null, null, 2131746444, new Object[0]) : fg6.a0(null, null, 2131746443, G2);
            }
            int i22 = this.d.E;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                iubVar.c(fg6.M0(2131748035, null), G2, false, false);
            } else {
                iubVar.c(fg6.M0(2131748036, null), G2, false, false);
            }
            if (this.d.E == 12) {
                iubVar.setEnabled(!r0.y0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            atb atbVar = (atb) ef9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.S) {
                atbVar.setText(fg6.M0(2131746427, null));
            } else {
                if (i == privacyControlActivity5.R) {
                    int i23 = privacyControlActivity5.E;
                    if (i23 == 10) {
                        String M0 = fg6.M0(2131746485, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        atbVar.setText(ul.P2(M0, -1, 0, new Runnable(this) { // from class: hu8
                            public final /* synthetic */ ku8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                ku8 ku8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ku8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = ku8Var.d;
                                        privacyControlActivity6.showDialog((qy0) xj.l(privacyControlActivity6.getParentActivity(), fg6.M0(2131751196, null), fg6.M0(2131751201, null), null, new iu8(ku8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        atbVar.setText(fg6.M0(2131746434, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    atbVar.setText(ul.F2(ul.P2(fg6.M0(2131746534, null), -1, 0, new Runnable(this) { // from class: hu8
                        public final /* synthetic */ ku8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            ku8 ku8Var = this.b;
                            switch (b5) {
                                case 0:
                                    ku8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = ku8Var.d;
                                    privacyControlActivity6.showDialog((qy0) xj.l(privacyControlActivity6.getParentActivity(), fg6.M0(2131751196, null), fg6.M0(2131751201, null), null, new iu8(ku8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
                                    break;
                            }
                        }
                    }, null), true));
                } else {
                    PrivacyControlActivity privacyControlActivity6 = this.d;
                    if (i == privacyControlActivity6.R) {
                        int i24 = privacyControlActivity6.E;
                        if (i24 == 6) {
                            if (privacyControlActivity6.K == 1 && privacyControlActivity6.L == 1) {
                                atbVar.setText(fg6.M0(2131746464, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new r1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) fg6.M0(2131746466, null)).append((CharSequence) "\n\n").append((CharSequence) fg6.M0(2131746463, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                atbVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            atbVar.setText(fg6.M0(2131746511, null));
                        } else if (i24 == 4) {
                            atbVar.setText(fg6.M0(2131746453, null));
                        } else if (i24 == 9) {
                            atbVar.setText(fg6.M0(2131746542, null));
                        } else if (i24 == 14) {
                            atbVar.setText(fg6.M0(2131746479, null));
                        } else if (i24 == 11) {
                            atbVar.setText(fg6.M0(2131746536, null));
                        } else if (i24 == 12) {
                            atbVar.setText(fg6.M0(2131746505, null));
                        } else if (i24 == 3) {
                            atbVar.setText(fg6.M0(2131746525, null));
                        } else if (i24 == 2) {
                            atbVar.setText(fg6.M0(2131742379, null));
                        } else if (i24 == 1) {
                            atbVar.setText(fg6.M0(2131742381, null));
                        } else {
                            atbVar.setText(fg6.M0(2131751643, null));
                        }
                    } else if (i == privacyControlActivity6.W) {
                        int i25 = privacyControlActivity6.E;
                        if (i25 == 6) {
                            atbVar.setText(fg6.M0(2131746465, null));
                        } else if (i25 == 5) {
                            atbVar.setText(fg6.M0(2131746510, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.K;
                            if (b5 == 2) {
                                atbVar.setText(ul.U2(fg6.M0(2131746450, null)));
                            } else if (b5 == 0) {
                                atbVar.setText(ul.U2(fg6.M0(2131746452, null)));
                            } else {
                                atbVar.setText(fg6.M0(2131746451, null));
                            }
                        } else if (i25 == 3) {
                            atbVar.setText(fg6.M0(2131751641, null));
                        } else if (i25 == 9) {
                            atbVar.setText(fg6.M0(2131746543, null));
                        } else if (i25 == 14) {
                            atbVar.setText(fg6.M0(2131746480, null));
                        } else if (i25 == 11) {
                            atbVar.setText(fg6.M0(2131746535, null));
                        } else if (i25 == 2) {
                            atbVar.setText(fg6.M0(2131751644, null));
                        } else if (i25 == 1) {
                            atbVar.setText(fg6.M0(2131751639, null));
                        } else if (i25 == 12) {
                            atbVar.setText(fg6.M0(2131751640, null));
                        } else if (i25 == 8) {
                            atbVar.setText(fg6.M0(2131746433, null));
                        } else if (i25 == 10) {
                            atbVar.setText(fg6.M0(2131746424, null));
                        } else {
                            atbVar.setText(fg6.M0(2131751638, null));
                        }
                    } else if (i == privacyControlActivity6.b0) {
                        atbVar.setText(fg6.M0(2131746941, null));
                    } else if (i == privacyControlActivity6.f0) {
                        atbVar.setText(fg6.M0(2131749059, null));
                    } else if (i == privacyControlActivity6.h0) {
                        atbVar.setText(fg6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746488 : 2131746489, null));
                    } else if (i == privacyControlActivity6.l0) {
                        float f = privacyControlActivity6.getMessagesController().n4.T1.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        atbVar.setText(fg6.a0(null, null, 2131746422, ec.J0(this.d.getMessagesController().n4.T1.f()), String.valueOf(((int) (((privacyControlActivity7.N * f) / 1000.0d) * privacyControlActivity7.getMessagesController().n4.D3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.m0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        ro2 ro2Var = new ro2(R.drawable.msg_input_gift, 0);
                        ro2Var.I = 0.583f;
                        ro2Var.J = 0.583f;
                        spannableString2.setSpan(ro2Var, 0, 1, 33);
                        atbVar.setText(fg6.V(null, null, 2131746503, spannableString2));
                    } else if (i == privacyControlActivity6.s0) {
                        atbVar.setText(fg6.M0(2131746499, null));
                    }
                }
            }
            qwb.h(svb.a7, null, atbVar);
            return;
        }
        if (i15 == 2) {
            vj5 vj5Var = (vj5) ef9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.P) {
                if (i == privacyControlActivity8.T) {
                    if (privacyControlActivity8.E == 10) {
                        vj5Var.setText(fg6.M0(2131746425, null));
                        return;
                    } else {
                        vj5Var.setText(fg6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.c0) {
                    vj5Var.setText(fg6.M0(2131746475, null));
                    return;
                }
                if (i == privacyControlActivity8.X) {
                    vj5Var.setText(fg6.M0(2131746461, null));
                    return;
                }
                if (i == privacyControlActivity8.j0) {
                    vj5Var.setText(fg6.M0(2131746423, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    vj5Var.setText(fg6.M0(2131746500, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.E;
            if (i26 == 6) {
                vj5Var.setText(fg6.M0(2131746462, null));
                return;
            }
            if (i26 == 5) {
                vj5Var.setText(fg6.M0(2131746507, null));
                return;
            }
            if (i26 == 4) {
                vj5Var.setText(fg6.M0(2131746449, null));
                return;
            }
            if (i26 == 9) {
                vj5Var.setText(fg6.M0(2131746541, null));
                return;
            }
            if (i26 == 14) {
                vj5Var.setText(fg6.M0(2131746478, null));
                return;
            }
            if (i26 == 3) {
                vj5Var.setText(fg6.M0(2131747429, null));
                return;
            }
            if (i26 == 2) {
                vj5Var.setText(fg6.M0(2131742380, null));
                return;
            }
            if (i26 == 1) {
                vj5Var.setText(fg6.M0(2131742382, null));
                return;
            }
            if (i26 == 8) {
                vj5Var.setText(fg6.M0(2131746431, null));
                return;
            }
            if (i26 == 10) {
                vj5Var.setText(fg6.M0(2131746484, null));
                return;
            }
            if (i26 == 11) {
                vj5Var.setText(fg6.M0(2131746531, null));
                return;
            } else if (i26 == 12) {
                vj5Var.setText(fg6.M0(2131746502, null));
                return;
            } else {
                vj5Var.setText(fg6.M0(2131748756, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    pua puaVar = (pua) ef9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = pua.a(new int[]{1, 10, 50, 100, yt7.d3, yt7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().n4.S1.f());
                        z58 z58Var = new z58(this, (byte) 15);
                        oua ouaVar = new oua();
                        ouaVar.c = a;
                        ouaVar.d = (byte) 20;
                        ouaVar.e = z58Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        puaVar.d((int) Utilities.k(privacyControlActivity9.N, privacyControlActivity9.getMessagesController().n4.S1.f(), 1L), ouaVar, new iu8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            osb osbVar = (osb) ef9Var.a;
            osbVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                osbVar.f(fg6.M0(2131749060, null), this.d.D0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                osbVar.f(fg6.M0(2131746504, null), this.d.F0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.n0) {
                osbVar.f(fg6.M0(2131746495, null), this.d.H0, true);
                if (!this.d.getUserConfig().p() && this.d.H0) {
                    i16 = R.drawable.permission_locked;
                }
                osbVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.o0) {
                osbVar.f(fg6.M0(2131746498, null), this.d.J0, true);
                if (!this.d.getUserConfig().p() && this.d.J0) {
                    i17 = R.drawable.permission_locked;
                }
                osbVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.p0) {
                osbVar.f(fg6.M0(2131746496, null), this.d.L0, true);
                if (!this.d.getUserConfig().p() && this.d.L0) {
                    i18 = R.drawable.permission_locked;
                }
                osbVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.q0) {
                osbVar.f(fg6.M0(2131746501, null), this.d.N0, true);
                if (!this.d.getUserConfig().p() && this.d.N0) {
                    i19 = R.drawable.permission_locked;
                }
                osbVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                osbVar.f(fg6.M0(2131746497, null), this.d.P0, false);
                if (!this.d.getUserConfig().p() && this.d.P0) {
                    i20 = R.drawable.permission_locked;
                }
                osbVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        k99 k99Var = (k99) ef9Var.a;
        k99Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.Q) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.i0) {
                        if (i == privacyControlActivity12.Z) {
                            k99Var.c(fg6.M0(2131748773, null), this.d.L == 1, false);
                        } else if (i == privacyControlActivity12.Y) {
                            k99Var.c(fg6.M0(2131748763, null), this.d.L == 0, true);
                        }
                        if (this.d.E != 12) {
                            k99Var.b(null, !r0.y0());
                            return;
                        }
                        return;
                    }
                }
            }
        }
        i6 = this.d.everybodyRow;
        PrivacyControlActivity privacyControlActivity13 = this.d;
        if (i == i6) {
            if (privacyControlActivity13.E == 3) {
                k99Var.c(fg6.M0(2131747428, null), this.d.K == 0, true);
            } else {
                k99Var.c(fg6.M0(2131748763, null), this.d.K == 0, true);
            }
        } else if (i == privacyControlActivity13.Q) {
            if (privacyControlActivity13.E != 8 || privacyControlActivity13.getUserConfig().p()) {
                PrivacyControlActivity privacyControlActivity14 = this.d;
                if (privacyControlActivity14.E == 10) {
                    if (!privacyControlActivity14.getMessagesController().n4.y2.f) {
                    }
                }
                i7 = this.d.E;
                if (i7 != 3) {
                    String M02 = fg6.M0(2131747433, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.K == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    k99Var.c(M02, z, (i10 == -1 && this.d.i0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = fg6.M0(2131746486, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.K == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    k99Var.c(M03, z2, (i9 == -1 && this.d.i0 == -1) ? false : true);
                } else {
                    String M04 = fg6.M0(2131748773, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.K == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    k99Var.c(M04, z3, (i8 == -1 && this.d.i0 == -1) ? false : true);
                }
            }
            k99Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.E;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.i0;
            int i28 = privacyControlActivity13.E;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    k99Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                k99Var.c(fg6.M0(2131746428, null), this.d.K == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.E == 10) {
                        if (!privacyControlActivity18.getMessagesController().n4.y2.f) {
                        }
                    }
                    if (this.d.E != 3) {
                        k99Var.c(fg6.M0(2131747426, null), this.d.K == 1, false);
                    } else {
                        k99Var.c(fg6.M0(2131748760, null), this.d.K == 1, false);
                    }
                }
                k99Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.E != 3) {
                }
            }
        }
        if (this.d.E != 12) {
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3;
        View view;
        byte b = 0;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                iub iubVar = new iub(context);
                iubVar.setCanDisable(true);
                view = iubVar;
                break;
            case 1:
                view = new atb(context);
                break;
            case 2:
                view = new vj5(context);
                break;
            case 3:
                view = new k99(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new xja(context, (to9) null);
                break;
            case 6:
                ksb ksbVar = new ksb(privacyControlActivity.getParentActivity());
                privacyControlActivity.w0 = ksbVar;
                if (privacyControlActivity.z0 == null) {
                    ksbVar.o(R.drawable.msg_addphoto, fg6.a0(null, null, 2131745190, new Object[0]), false);
                } else {
                    ksbVar.o(R.drawable.msg_addphoto, fg6.a0("UpdatePhotoForRest", null, 2131743414, new Object[0]), true);
                }
                privacyControlActivity.w0.setBackgroundDrawable(svb.M0(false));
                privacyControlActivity.w0.g(svb.v6, svb.u6);
                privacyControlActivity.v0 = new d99(R.raw.camera_outline, ul.M(50.0f), ul.M(50.0f), false, null);
                privacyControlActivity.w0.e.setTranslationX(-ul.M(8.0f));
                privacyControlActivity.w0.e.setAnimation(privacyControlActivity.v0);
                view = privacyControlActivity.w0;
                break;
            case 7:
                privacyControlActivity.x0 = new gf0(privacyControlActivity.getParentActivity());
                privacyControlActivity.y0 = new bw2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.z0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.A0;
                    gf0 gf0Var = privacyControlActivity.x0;
                    if (photo != null) {
                        sr5 i4 = sr5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        gf0Var.n(i4, "50_50", null, uic.h(i3).f());
                    } else {
                        sr5 e = sr5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        gf0Var.n(e, "50_50", null, uic.h(i2).f());
                    }
                }
                privacyControlActivity.y0.addView(privacyControlActivity.x0, n0f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.y0.k(fg6.M0(2131745964, null), false);
                privacyControlActivity.y0.getImageView().setVisibility(0);
                privacyControlActivity.y0.setBackgroundDrawable(svb.M0(false));
                bw2 bw2Var = privacyControlActivity.y0;
                int i5 = svb.p7;
                bw2Var.g(i5, i5);
                view = privacyControlActivity.y0;
                break;
            case 8:
                nvbVar = ((e) privacyControlActivity).resourceProvider;
                view = new osb(context, nvbVar);
                break;
            case 9:
                nvbVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new pua(context, nvbVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                nvbVar3 = ((e) privacyControlActivity).resourceProvider;
                g61 g61Var = new g61(nvbVar3, context, true);
                g61Var.setRoundRadius(24);
                ro2 ro2Var = new ro2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131746429, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(ro2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                g61Var.i(spannableStringBuilder, false, true);
                g61Var.setOnClickListener(new gu8(this, b));
                frameLayout.addView(g61Var, n0f.d(-1, 48.0f, yt7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new md9(view);
    }
}
