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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fs8 extends tb9 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public fs8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = zc9Var.b();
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

    @Override // cc9
    public final int b() {
        return this.d.t0;
    }

    @Override // cc9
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
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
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
        int i15 = zc9Var.f;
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
            vrb vrbVar = (vrb) zc9Var.a;
            cub.X(vrbVar.getTextView(), etb.G6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.U) {
                String G = privacyControlActivity.I.size() != 0 ? ue6.G(E(this.d.I), "Users", new Object[0]) : ue6.M0(2131751118, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.F[privacyControlActivity2.K == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.I;
                    G = (arrayList == null || arrayList.isEmpty()) ? ue6.a0(null, null, 2131746499, new Object[0]) : ue6.a0(null, null, 2131746498, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.E != 10) {
                    boolean[] zArr = privacyControlActivity3.G;
                    byte b2 = privacyControlActivity3.K;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.I;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? ue6.a0(null, null, 2131746486, new Object[0]) : ue6.a0(null, null, 2131746485, G);
                    }
                }
                int i21 = this.d.E;
                if (i21 == 10) {
                    vrbVar.c(ue6.M0(2131746468, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    vrbVar.c(ue6.M0(2131754253, null), G, false, this.d.V != -1);
                } else {
                    vrbVar.c(ue6.M0(2131754254, null), G, false, this.d.V != -1);
                }
                if (this.d.E == 12) {
                    vrbVar.setEnabled(!r0.y0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.V) {
                if (i == privacyControlActivity.d0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    vrbVar.c(ue6.M0(2131746518, null), pw2.r(i2).t(3) ? ue6.M0(2131748525, null) : PrivacySettingsActivity.A0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.g0) {
                        vrbVar.b(ue6.M0(privacyControlActivity.getUserConfig().p() ? 2131746532 : 2131746533, null), false);
                        cub.X(vrbVar.getTextView(), etb.n6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.J.size() != 0 ? ue6.G(E(this.d.J), "Users", new Object[0]) : ue6.M0(2131751118, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.G;
            byte b3 = privacyControlActivity4.K;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.J;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? ue6.a0(null, null, 2131746486, new Object[0]) : ue6.a0(null, null, 2131746485, G2);
            }
            int i22 = this.d.E;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                vrbVar.c(ue6.M0(2131748037, null), G2, false, false);
            } else {
                vrbVar.c(ue6.M0(2131748038, null), G2, false, false);
            }
            if (this.d.E == 12) {
                vrbVar.setEnabled(!r0.y0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            nqb nqbVar = (nqb) zc9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.S) {
                nqbVar.setText(ue6.M0(2131746469, null));
            } else {
                if (i == privacyControlActivity5.R) {
                    int i23 = privacyControlActivity5.E;
                    if (i23 == 10) {
                        String M0 = ue6.M0(2131746527, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        nqbVar.setText(gl.O2(M0, -1, 0, new Runnable(this) { // from class: cs8
                            public final /* synthetic */ fs8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                fs8 fs8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        fs8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = fs8Var.d;
                                        privacyControlActivity6.showDialog((yx0) ij.l(privacyControlActivity6.getParentActivity(), ue6.M0(2131751195, null), ue6.M0(2131751200, null), null, new ds8(fs8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        nqbVar.setText(ue6.M0(2131746476, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    nqbVar.setText(gl.E2(gl.O2(ue6.M0(2131746576, null), -1, 0, new Runnable(this) { // from class: cs8
                        public final /* synthetic */ fs8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            fs8 fs8Var = this.b;
                            switch (b5) {
                                case 0:
                                    fs8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = fs8Var.d;
                                    privacyControlActivity6.showDialog((yx0) ij.l(privacyControlActivity6.getParentActivity(), ue6.M0(2131751195, null), ue6.M0(2131751200, null), null, new ds8(fs8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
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
                                nqbVar.setText(ue6.M0(2131746506, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new r1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) ue6.M0(2131746508, null)).append((CharSequence) "\n\n").append((CharSequence) ue6.M0(2131746505, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                nqbVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            nqbVar.setText(ue6.M0(2131746553, null));
                        } else if (i24 == 4) {
                            nqbVar.setText(ue6.M0(2131746495, null));
                        } else if (i24 == 9) {
                            nqbVar.setText(ue6.M0(2131746584, null));
                        } else if (i24 == 14) {
                            nqbVar.setText(ue6.M0(2131746521, null));
                        } else if (i24 == 11) {
                            nqbVar.setText(ue6.M0(2131746578, null));
                        } else if (i24 == 12) {
                            nqbVar.setText(ue6.M0(2131746547, null));
                        } else if (i24 == 3) {
                            nqbVar.setText(ue6.M0(2131746567, null));
                        } else if (i24 == 2) {
                            nqbVar.setText(ue6.M0(2131742427, null));
                        } else if (i24 == 1) {
                            nqbVar.setText(ue6.M0(2131742429, null));
                        } else {
                            nqbVar.setText(ue6.M0(2131751642, null));
                        }
                    } else if (i == privacyControlActivity6.W) {
                        int i25 = privacyControlActivity6.E;
                        if (i25 == 6) {
                            nqbVar.setText(ue6.M0(2131746507, null));
                        } else if (i25 == 5) {
                            nqbVar.setText(ue6.M0(2131746552, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.K;
                            if (b5 == 2) {
                                nqbVar.setText(gl.T2(ue6.M0(2131746492, null)));
                            } else if (b5 == 0) {
                                nqbVar.setText(gl.T2(ue6.M0(2131746494, null)));
                            } else {
                                nqbVar.setText(ue6.M0(2131746493, null));
                            }
                        } else if (i25 == 3) {
                            nqbVar.setText(ue6.M0(2131751640, null));
                        } else if (i25 == 9) {
                            nqbVar.setText(ue6.M0(2131746585, null));
                        } else if (i25 == 14) {
                            nqbVar.setText(ue6.M0(2131746522, null));
                        } else if (i25 == 11) {
                            nqbVar.setText(ue6.M0(2131746577, null));
                        } else if (i25 == 2) {
                            nqbVar.setText(ue6.M0(2131751643, null));
                        } else if (i25 == 1) {
                            nqbVar.setText(ue6.M0(2131751638, null));
                        } else if (i25 == 12) {
                            nqbVar.setText(ue6.M0(2131751639, null));
                        } else if (i25 == 8) {
                            nqbVar.setText(ue6.M0(2131746475, null));
                        } else if (i25 == 10) {
                            nqbVar.setText(ue6.M0(2131746466, null));
                        } else {
                            nqbVar.setText(ue6.M0(2131751637, null));
                        }
                    } else if (i == privacyControlActivity6.b0) {
                        nqbVar.setText(ue6.M0(2131746983, null));
                    } else if (i == privacyControlActivity6.f0) {
                        nqbVar.setText(ue6.M0(2131749058, null));
                    } else if (i == privacyControlActivity6.h0) {
                        nqbVar.setText(ue6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746530 : 2131746531, null));
                    } else if (i == privacyControlActivity6.l0) {
                        float f = privacyControlActivity6.getMessagesController().l4.R1.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        nqbVar.setText(ue6.a0(null, null, 2131746464, bc.J0(this.d.getMessagesController().l4.R1.f()), String.valueOf(((int) (((privacyControlActivity7.N * f) / 1000.0d) * privacyControlActivity7.getMessagesController().l4.B3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.m0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        zn2 zn2Var = new zn2(R.drawable.msg_input_gift, 0);
                        zn2Var.I = 0.583f;
                        zn2Var.J = 0.583f;
                        spannableString2.setSpan(zn2Var, 0, 1, 33);
                        nqbVar.setText(ue6.V(null, null, 2131746545, spannableString2));
                    } else if (i == privacyControlActivity6.s0) {
                        nqbVar.setText(ue6.M0(2131746541, null));
                    }
                }
            }
            cub.h(etb.a7, null, nqbVar);
            return;
        }
        if (i15 == 2) {
            li5 li5Var = (li5) zc9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.P) {
                if (i == privacyControlActivity8.T) {
                    if (privacyControlActivity8.E == 10) {
                        li5Var.setText(ue6.M0(2131746467, null));
                        return;
                    } else {
                        li5Var.setText(ue6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.c0) {
                    li5Var.setText(ue6.M0(2131746517, null));
                    return;
                }
                if (i == privacyControlActivity8.X) {
                    li5Var.setText(ue6.M0(2131746503, null));
                    return;
                }
                if (i == privacyControlActivity8.j0) {
                    li5Var.setText(ue6.M0(2131746465, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    li5Var.setText(ue6.M0(2131746542, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.E;
            if (i26 == 6) {
                li5Var.setText(ue6.M0(2131746504, null));
                return;
            }
            if (i26 == 5) {
                li5Var.setText(ue6.M0(2131746549, null));
                return;
            }
            if (i26 == 4) {
                li5Var.setText(ue6.M0(2131746491, null));
                return;
            }
            if (i26 == 9) {
                li5Var.setText(ue6.M0(2131746583, null));
                return;
            }
            if (i26 == 14) {
                li5Var.setText(ue6.M0(2131746520, null));
                return;
            }
            if (i26 == 3) {
                li5Var.setText(ue6.M0(2131747471, null));
                return;
            }
            if (i26 == 2) {
                li5Var.setText(ue6.M0(2131742428, null));
                return;
            }
            if (i26 == 1) {
                li5Var.setText(ue6.M0(2131742430, null));
                return;
            }
            if (i26 == 8) {
                li5Var.setText(ue6.M0(2131746473, null));
                return;
            }
            if (i26 == 10) {
                li5Var.setText(ue6.M0(2131746526, null));
                return;
            }
            if (i26 == 11) {
                li5Var.setText(ue6.M0(2131746573, null));
                return;
            } else if (i26 == 12) {
                li5Var.setText(ue6.M0(2131746544, null));
                return;
            } else {
                li5Var.setText(ue6.M0(2131748758, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    bsa bsaVar = (bsa) zc9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = bsa.a(new int[]{1, 10, 50, 100, or7.d3, or7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().l4.Q1.f());
                        s38 s38Var = new s38(this, (byte) 15);
                        asa asaVar = new asa();
                        asaVar.c = a;
                        asaVar.d = (byte) 20;
                        asaVar.e = s38Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        bsaVar.d((int) Utilities.k(privacyControlActivity9.N, privacyControlActivity9.getMessagesController().l4.Q1.f(), 1L), asaVar, new ds8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            bqb bqbVar = (bqb) zc9Var.a;
            bqbVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                bqbVar.f(ue6.M0(2131749059, null), this.d.D0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                bqbVar.f(ue6.M0(2131746546, null), this.d.F0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.n0) {
                bqbVar.f(ue6.M0(2131746537, null), this.d.H0, true);
                if (!this.d.getUserConfig().p() && this.d.H0) {
                    i16 = R.drawable.permission_locked;
                }
                bqbVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.o0) {
                bqbVar.f(ue6.M0(2131746540, null), this.d.J0, true);
                if (!this.d.getUserConfig().p() && this.d.J0) {
                    i17 = R.drawable.permission_locked;
                }
                bqbVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.p0) {
                bqbVar.f(ue6.M0(2131746538, null), this.d.L0, true);
                if (!this.d.getUserConfig().p() && this.d.L0) {
                    i18 = R.drawable.permission_locked;
                }
                bqbVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.q0) {
                bqbVar.f(ue6.M0(2131746543, null), this.d.N0, true);
                if (!this.d.getUserConfig().p() && this.d.N0) {
                    i19 = R.drawable.permission_locked;
                }
                bqbVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                bqbVar.f(ue6.M0(2131746539, null), this.d.P0, false);
                if (!this.d.getUserConfig().p() && this.d.P0) {
                    i20 = R.drawable.permission_locked;
                }
                bqbVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        a79 a79Var = (a79) zc9Var.a;
        a79Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.Q) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.i0) {
                        if (i == privacyControlActivity12.Z) {
                            a79Var.c(ue6.M0(2131748775, null), this.d.L == 1, false);
                        } else if (i == privacyControlActivity12.Y) {
                            a79Var.c(ue6.M0(2131748765, null), this.d.L == 0, true);
                        }
                        if (this.d.E != 12) {
                            a79Var.b(null, !r0.y0());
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
                a79Var.c(ue6.M0(2131747470, null), this.d.K == 0, true);
            } else {
                a79Var.c(ue6.M0(2131748765, null), this.d.K == 0, true);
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
                    String M02 = ue6.M0(2131747475, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.K == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    a79Var.c(M02, z, (i10 == -1 && this.d.i0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = ue6.M0(2131746528, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.K == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    a79Var.c(M03, z2, (i9 == -1 && this.d.i0 == -1) ? false : true);
                } else {
                    String M04 = ue6.M0(2131748775, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.K == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    a79Var.c(M04, z3, (i8 == -1 && this.d.i0 == -1) ? false : true);
                }
            }
            a79Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.E;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.i0;
            int i28 = privacyControlActivity13.E;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    a79Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                a79Var.c(ue6.M0(2131746470, null), this.d.K == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.E == 10) {
                        if (!privacyControlActivity18.getMessagesController().l4.w2.f) {
                        }
                    }
                    if (this.d.E != 3) {
                        a79Var.c(ue6.M0(2131747468, null), this.d.K == 1, false);
                    } else {
                        a79Var.c(ue6.M0(2131748762, null), this.d.K == 1, false);
                    }
                }
                a79Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.E != 3) {
                }
            }
        }
        if (this.d.E != 12) {
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        atb atbVar;
        atb atbVar2;
        atb atbVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                vrb vrbVar = new vrb(context);
                vrbVar.setCanDisable(true);
                view = vrbVar;
                break;
            case 1:
                view = new nqb(context);
                break;
            case 2:
                view = new li5(context);
                break;
            case 3:
                view = new a79(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new pha(context, (nm9) null);
                break;
            case 6:
                xpb xpbVar = new xpb(privacyControlActivity.getParentActivity());
                privacyControlActivity.w0 = xpbVar;
                if (privacyControlActivity.z0 == null) {
                    xpbVar.o(R.drawable.msg_addphoto, ue6.a0(null, null, 2131745235, new Object[0]), false);
                } else {
                    xpbVar.o(R.drawable.msg_addphoto, ue6.a0("UpdatePhotoForRest", null, 2131743462, new Object[0]), true);
                }
                privacyControlActivity.w0.setBackgroundDrawable(etb.L0(false));
                privacyControlActivity.w0.g(etb.v6, etb.u6);
                privacyControlActivity.v0 = new t69(R.raw.camera_outline, gl.M(50.0f), gl.M(50.0f), false, null);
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
                        iq5 i4 = iq5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        ne0Var.n(i4, "50_50", null, dgc.h(i3).f());
                    } else {
                        iq5 e = iq5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        ne0Var.n(e, "50_50", null, dgc.h(i2).f());
                    }
                }
                privacyControlActivity.y0.addView(privacyControlActivity.x0, vxe.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.y0.k(ue6.M0(2131746006, null), false);
                privacyControlActivity.y0.getImageView().setVisibility(0);
                privacyControlActivity.y0.setBackgroundDrawable(etb.L0(false));
                dv2 dv2Var = privacyControlActivity.y0;
                int i5 = etb.p7;
                dv2Var.g(i5, i5);
                view = privacyControlActivity.y0;
                break;
            case 8:
                atbVar = ((e) privacyControlActivity).resourceProvider;
                view = new bqb(context, atbVar);
                break;
            case 9:
                atbVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new bsa(context, atbVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                atbVar3 = ((e) privacyControlActivity).resourceProvider;
                o51 o51Var = new o51(atbVar3, context, true);
                o51Var.setRoundRadius(24);
                zn2 zn2Var = new zn2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131746471, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                o51Var.i(spannableStringBuilder, false, true);
                o51Var.setOnClickListener(new yu7(this, (byte) 29));
                frameLayout.addView(o51Var, vxe.d(-1, 48.0f, or7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new eb9(view);
    }
}
