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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ds8 extends sb9 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public ds8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = yc9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.d0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!pw2.r(i7).t(3)) {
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
        if (privacyControlActivity.E == 12 && privacyControlActivity.x0()) {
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

    @Override // bc9
    public final int b() {
        return this.d.t0;
    }

    @Override // bc9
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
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
        int i15 = yc9Var.f;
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
            trb trbVar = (trb) yc9Var.a;
            aub.X(trbVar.getTextView(), ctb.G6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.U) {
                String G = privacyControlActivity.I.size() != 0 ? ve6.G(E(this.d.I), "Users", new Object[0]) : ve6.M0(2131751118, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.F[privacyControlActivity2.K == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.I;
                    G = (arrayList == null || arrayList.isEmpty()) ? ve6.a0(null, null, 2131746501, new Object[0]) : ve6.a0(null, null, 2131746500, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.E != 10) {
                    boolean[] zArr = privacyControlActivity3.G;
                    byte b2 = privacyControlActivity3.K;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.I;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? ve6.a0(null, null, 2131746488, new Object[0]) : ve6.a0(null, null, 2131746487, G);
                    }
                }
                int i21 = this.d.E;
                if (i21 == 10) {
                    trbVar.c(ve6.M0(2131746470, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    trbVar.c(ve6.M0(2131754253, null), G, false, this.d.V != -1);
                } else {
                    trbVar.c(ve6.M0(2131754254, null), G, false, this.d.V != -1);
                }
                if (this.d.E == 12) {
                    trbVar.setEnabled(!r0.x0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.V) {
                if (i == privacyControlActivity.d0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    trbVar.c(ve6.M0(2131746520, null), pw2.r(i2).t(3) ? ve6.M0(2131748525, null) : PrivacySettingsActivity.z0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.g0) {
                        trbVar.b(ve6.M0(privacyControlActivity.getUserConfig().p() ? 2131746534 : 2131746535, null), false);
                        aub.X(trbVar.getTextView(), ctb.n6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.J.size() != 0 ? ve6.G(E(this.d.J), "Users", new Object[0]) : ve6.M0(2131751118, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.G;
            byte b3 = privacyControlActivity4.K;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.J;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? ve6.a0(null, null, 2131746488, new Object[0]) : ve6.a0(null, null, 2131746487, G2);
            }
            int i22 = this.d.E;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                trbVar.c(ve6.M0(2131748037, null), G2, false, false);
            } else {
                trbVar.c(ve6.M0(2131748038, null), G2, false, false);
            }
            if (this.d.E == 12) {
                trbVar.setEnabled(!r0.x0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            lqb lqbVar = (lqb) yc9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.S) {
                lqbVar.setText(ve6.M0(2131746471, null));
            } else {
                if (i == privacyControlActivity5.R) {
                    int i23 = privacyControlActivity5.E;
                    if (i23 == 10) {
                        String M0 = ve6.M0(2131746529, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        lqbVar.setText(gl.O2(M0, -1, 0, new Runnable(this) { // from class: as8
                            public final /* synthetic */ ds8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                ds8 ds8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ds8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = ds8Var.d;
                                        privacyControlActivity6.showDialog((yx0) ij.l(privacyControlActivity6.getParentActivity(), ve6.M0(2131751195, null), ve6.M0(2131751200, null), null, new bs8(ds8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        lqbVar.setText(ve6.M0(2131746478, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    lqbVar.setText(gl.E2(gl.O2(ve6.M0(2131746578, null), -1, 0, new Runnable(this) { // from class: as8
                        public final /* synthetic */ ds8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            ds8 ds8Var = this.b;
                            switch (b5) {
                                case 0:
                                    ds8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = ds8Var.d;
                                    privacyControlActivity6.showDialog((yx0) ij.l(privacyControlActivity6.getParentActivity(), ve6.M0(2131751195, null), ve6.M0(2131751200, null), null, new bs8(ds8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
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
                                lqbVar.setText(ve6.M0(2131746508, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new r1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) ve6.M0(2131746510, null)).append((CharSequence) "\n\n").append((CharSequence) ve6.M0(2131746507, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                lqbVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            lqbVar.setText(ve6.M0(2131746555, null));
                        } else if (i24 == 4) {
                            lqbVar.setText(ve6.M0(2131746497, null));
                        } else if (i24 == 9) {
                            lqbVar.setText(ve6.M0(2131746586, null));
                        } else if (i24 == 14) {
                            lqbVar.setText(ve6.M0(2131746523, null));
                        } else if (i24 == 11) {
                            lqbVar.setText(ve6.M0(2131746580, null));
                        } else if (i24 == 12) {
                            lqbVar.setText(ve6.M0(2131746549, null));
                        } else if (i24 == 3) {
                            lqbVar.setText(ve6.M0(2131746569, null));
                        } else if (i24 == 2) {
                            lqbVar.setText(ve6.M0(2131742429, null));
                        } else if (i24 == 1) {
                            lqbVar.setText(ve6.M0(2131742431, null));
                        } else {
                            lqbVar.setText(ve6.M0(2131751642, null));
                        }
                    } else if (i == privacyControlActivity6.W) {
                        int i25 = privacyControlActivity6.E;
                        if (i25 == 6) {
                            lqbVar.setText(ve6.M0(2131746509, null));
                        } else if (i25 == 5) {
                            lqbVar.setText(ve6.M0(2131746554, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.K;
                            if (b5 == 2) {
                                lqbVar.setText(gl.T2(ve6.M0(2131746494, null)));
                            } else if (b5 == 0) {
                                lqbVar.setText(gl.T2(ve6.M0(2131746496, null)));
                            } else {
                                lqbVar.setText(ve6.M0(2131746495, null));
                            }
                        } else if (i25 == 3) {
                            lqbVar.setText(ve6.M0(2131751640, null));
                        } else if (i25 == 9) {
                            lqbVar.setText(ve6.M0(2131746587, null));
                        } else if (i25 == 14) {
                            lqbVar.setText(ve6.M0(2131746524, null));
                        } else if (i25 == 11) {
                            lqbVar.setText(ve6.M0(2131746579, null));
                        } else if (i25 == 2) {
                            lqbVar.setText(ve6.M0(2131751643, null));
                        } else if (i25 == 1) {
                            lqbVar.setText(ve6.M0(2131751638, null));
                        } else if (i25 == 12) {
                            lqbVar.setText(ve6.M0(2131751639, null));
                        } else if (i25 == 8) {
                            lqbVar.setText(ve6.M0(2131746477, null));
                        } else if (i25 == 10) {
                            lqbVar.setText(ve6.M0(2131746468, null));
                        } else {
                            lqbVar.setText(ve6.M0(2131751637, null));
                        }
                    } else if (i == privacyControlActivity6.b0) {
                        lqbVar.setText(ve6.M0(2131746985, null));
                    } else if (i == privacyControlActivity6.f0) {
                        lqbVar.setText(ve6.M0(2131749058, null));
                    } else if (i == privacyControlActivity6.h0) {
                        lqbVar.setText(ve6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746532 : 2131746533, null));
                    } else if (i == privacyControlActivity6.l0) {
                        float f = privacyControlActivity6.getMessagesController().l4.R1.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        lqbVar.setText(ve6.a0(null, null, 2131746466, bc.I0(this.d.getMessagesController().l4.R1.f()), String.valueOf(((int) (((privacyControlActivity7.N * f) / 1000.0d) * privacyControlActivity7.getMessagesController().l4.B3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.m0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        zn2 zn2Var = new zn2(R.drawable.msg_input_gift, 0);
                        zn2Var.I = 0.583f;
                        zn2Var.J = 0.583f;
                        spannableString2.setSpan(zn2Var, 0, 1, 33);
                        lqbVar.setText(ve6.V(null, null, 2131746547, spannableString2));
                    } else if (i == privacyControlActivity6.s0) {
                        lqbVar.setText(ve6.M0(2131746543, null));
                    }
                }
            }
            aub.h(ctb.a7, null, lqbVar);
            return;
        }
        if (i15 == 2) {
            mi5 mi5Var = (mi5) yc9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.P) {
                if (i == privacyControlActivity8.T) {
                    if (privacyControlActivity8.E == 10) {
                        mi5Var.setText(ve6.M0(2131746469, null));
                        return;
                    } else {
                        mi5Var.setText(ve6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.c0) {
                    mi5Var.setText(ve6.M0(2131746519, null));
                    return;
                }
                if (i == privacyControlActivity8.X) {
                    mi5Var.setText(ve6.M0(2131746505, null));
                    return;
                }
                if (i == privacyControlActivity8.j0) {
                    mi5Var.setText(ve6.M0(2131746467, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    mi5Var.setText(ve6.M0(2131746544, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.E;
            if (i26 == 6) {
                mi5Var.setText(ve6.M0(2131746506, null));
                return;
            }
            if (i26 == 5) {
                mi5Var.setText(ve6.M0(2131746551, null));
                return;
            }
            if (i26 == 4) {
                mi5Var.setText(ve6.M0(2131746493, null));
                return;
            }
            if (i26 == 9) {
                mi5Var.setText(ve6.M0(2131746585, null));
                return;
            }
            if (i26 == 14) {
                mi5Var.setText(ve6.M0(2131746522, null));
                return;
            }
            if (i26 == 3) {
                mi5Var.setText(ve6.M0(2131747473, null));
                return;
            }
            if (i26 == 2) {
                mi5Var.setText(ve6.M0(2131742430, null));
                return;
            }
            if (i26 == 1) {
                mi5Var.setText(ve6.M0(2131742432, null));
                return;
            }
            if (i26 == 8) {
                mi5Var.setText(ve6.M0(2131746475, null));
                return;
            }
            if (i26 == 10) {
                mi5Var.setText(ve6.M0(2131746528, null));
                return;
            }
            if (i26 == 11) {
                mi5Var.setText(ve6.M0(2131746575, null));
                return;
            } else if (i26 == 12) {
                mi5Var.setText(ve6.M0(2131746546, null));
                return;
            } else {
                mi5Var.setText(ve6.M0(2131748758, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    asa asaVar = (asa) yc9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = asa.a(new int[]{1, 10, 50, 100, nr7.d3, nr7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().l4.Q1.f());
                        d38 d38Var = new d38(this, (byte) 16);
                        zra zraVar = new zra();
                        zraVar.c = a;
                        zraVar.d = (byte) 20;
                        zraVar.e = d38Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        asaVar.d((int) Utilities.k(privacyControlActivity9.N, privacyControlActivity9.getMessagesController().l4.Q1.f(), 1L), zraVar, new bs8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            zpb zpbVar = (zpb) yc9Var.a;
            zpbVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                zpbVar.f(ve6.M0(2131749059, null), this.d.D0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                zpbVar.f(ve6.M0(2131746548, null), this.d.F0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.n0) {
                zpbVar.f(ve6.M0(2131746539, null), this.d.H0, true);
                if (!this.d.getUserConfig().p() && this.d.H0) {
                    i16 = R.drawable.permission_locked;
                }
                zpbVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.o0) {
                zpbVar.f(ve6.M0(2131746542, null), this.d.J0, true);
                if (!this.d.getUserConfig().p() && this.d.J0) {
                    i17 = R.drawable.permission_locked;
                }
                zpbVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.p0) {
                zpbVar.f(ve6.M0(2131746540, null), this.d.L0, true);
                if (!this.d.getUserConfig().p() && this.d.L0) {
                    i18 = R.drawable.permission_locked;
                }
                zpbVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.q0) {
                zpbVar.f(ve6.M0(2131746545, null), this.d.N0, true);
                if (!this.d.getUserConfig().p() && this.d.N0) {
                    i19 = R.drawable.permission_locked;
                }
                zpbVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                zpbVar.f(ve6.M0(2131746541, null), this.d.P0, false);
                if (!this.d.getUserConfig().p() && this.d.P0) {
                    i20 = R.drawable.permission_locked;
                }
                zpbVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        y69 y69Var = (y69) yc9Var.a;
        y69Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.Q) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.i0) {
                        if (i == privacyControlActivity12.Z) {
                            y69Var.c(ve6.M0(2131748775, null), this.d.L == 1, false);
                        } else if (i == privacyControlActivity12.Y) {
                            y69Var.c(ve6.M0(2131748765, null), this.d.L == 0, true);
                        }
                        if (this.d.E != 12) {
                            y69Var.b(null, !r0.x0());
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
                y69Var.c(ve6.M0(2131747472, null), this.d.K == 0, true);
            } else {
                y69Var.c(ve6.M0(2131748765, null), this.d.K == 0, true);
            }
        } else if (i == privacyControlActivity13.Q) {
            if (privacyControlActivity13.E != 8 || privacyControlActivity13.getUserConfig().p()) {
                PrivacyControlActivity privacyControlActivity14 = this.d;
                if (privacyControlActivity14.E == 10) {
                    if (!privacyControlActivity14.getMessagesController().l4.w2.f) {
                    }
                }
                i7 = this.d.E;
                if (i7 != 3) {
                    String M02 = ve6.M0(2131747477, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.K == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    y69Var.c(M02, z, (i10 == -1 && this.d.i0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = ve6.M0(2131746530, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.K == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    y69Var.c(M03, z2, (i9 == -1 && this.d.i0 == -1) ? false : true);
                } else {
                    String M04 = ve6.M0(2131748775, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.K == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    y69Var.c(M04, z3, (i8 == -1 && this.d.i0 == -1) ? false : true);
                }
            }
            y69Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.E;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.i0;
            int i28 = privacyControlActivity13.E;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    y69Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                y69Var.c(ve6.M0(2131746472, null), this.d.K == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.E == 10) {
                        if (!privacyControlActivity18.getMessagesController().l4.w2.f) {
                        }
                    }
                    if (this.d.E != 3) {
                        y69Var.c(ve6.M0(2131747470, null), this.d.K == 1, false);
                    } else {
                        y69Var.c(ve6.M0(2131748762, null), this.d.K == 1, false);
                    }
                }
                y69Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.E != 3) {
                }
            }
        }
        if (this.d.E != 12) {
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        ysb ysbVar;
        ysb ysbVar2;
        ysb ysbVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                trb trbVar = new trb(context);
                trbVar.setCanDisable(true);
                view = trbVar;
                break;
            case 1:
                view = new lqb(context);
                break;
            case 2:
                view = new mi5(context);
                break;
            case 3:
                view = new y69(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new oha(context, (mm9) null);
                break;
            case 6:
                vpb vpbVar = new vpb(privacyControlActivity.getParentActivity());
                privacyControlActivity.w0 = vpbVar;
                if (privacyControlActivity.z0 == null) {
                    vpbVar.o(R.drawable.msg_addphoto, ve6.a0(null, null, 2131745237, new Object[0]), false);
                } else {
                    vpbVar.o(R.drawable.msg_addphoto, ve6.a0("UpdatePhotoForRest", null, 2131743464, new Object[0]), true);
                }
                privacyControlActivity.w0.setBackgroundDrawable(ctb.L0(false));
                privacyControlActivity.w0.g(ctb.v6, ctb.u6);
                privacyControlActivity.v0 = new r69(R.raw.camera_outline, gl.M(50.0f), gl.M(50.0f), false, null);
                privacyControlActivity.w0.e.setTranslationX(-gl.M(8.0f));
                privacyControlActivity.w0.e.setAnimation(privacyControlActivity.v0);
                view = privacyControlActivity.w0;
                break;
            case 7:
                privacyControlActivity.x0 = new ne0(privacyControlActivity.getParentActivity());
                privacyControlActivity.y0 = new dv2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.z0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.A0;
                    ne0 ne0Var = privacyControlActivity.x0;
                    if (photo != null) {
                        jq5 i4 = jq5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        ne0Var.n(i4, "50_50", null, bgc.h(i3).f());
                    } else {
                        jq5 e = jq5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        ne0Var.n(e, "50_50", null, bgc.h(i2).f());
                    }
                }
                privacyControlActivity.y0.addView(privacyControlActivity.x0, uxe.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.y0.k(ve6.M0(2131746008, null), false);
                privacyControlActivity.y0.getImageView().setVisibility(0);
                privacyControlActivity.y0.setBackgroundDrawable(ctb.L0(false));
                dv2 dv2Var = privacyControlActivity.y0;
                int i5 = ctb.p7;
                dv2Var.g(i5, i5);
                view = privacyControlActivity.y0;
                break;
            case 8:
                ysbVar = ((e) privacyControlActivity).resourceProvider;
                view = new zpb(context, ysbVar);
                break;
            case 9:
                ysbVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new asa(context, ysbVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                ysbVar3 = ((e) privacyControlActivity).resourceProvider;
                o51 o51Var = new o51(ysbVar3, context, true);
                o51Var.setRoundRadius(24);
                zn2 zn2Var = new zn2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131746473, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                o51Var.i(spannableStringBuilder, false, true);
                o51Var.setOnClickListener(new xu7(this, (byte) 29));
                frameLayout.addView(o51Var, uxe.d(-1, 48.0f, nr7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new db9(view);
    }
}
