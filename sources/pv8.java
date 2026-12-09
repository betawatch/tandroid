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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pv8 extends gf9 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public pv8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = ig9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.d0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!sx2.r(i7).t(3)) {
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

    @Override // mf9
    public final int b() {
        return this.d.t0;
    }

    @Override // mf9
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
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
        int i15 = ig9Var.f;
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
            evb evbVar = (evb) ig9Var.a;
            lxb.X(evbVar.getTextView(), nwb.G6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.U) {
                String G = privacyControlActivity.I.size() != 0 ? kh6.G(E(this.d.I), "Users", new Object[0]) : kh6.M0(2131751119, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.F[privacyControlActivity2.K == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.I;
                    G = (arrayList == null || arrayList.isEmpty()) ? kh6.a0(null, null, 2131746448, new Object[0]) : kh6.a0(null, null, 2131746447, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.E != 10) {
                    boolean[] zArr = privacyControlActivity3.G;
                    byte b2 = privacyControlActivity3.K;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.I;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? kh6.a0(null, null, 2131746435, new Object[0]) : kh6.a0(null, null, 2131746434, G);
                    }
                }
                int i21 = this.d.E;
                if (i21 == 10) {
                    evbVar.c(kh6.M0(2131746417, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    evbVar.c(kh6.M0(2131754253, null), G, false, this.d.V != -1);
                } else {
                    evbVar.c(kh6.M0(2131754254, null), G, false, this.d.V != -1);
                }
                if (this.d.E == 12) {
                    evbVar.setEnabled(!r0.y0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.V) {
                if (i == privacyControlActivity.d0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    evbVar.c(kh6.M0(2131746467, null), sx2.r(i2).t(3) ? kh6.M0(2131748514, null) : PrivacySettingsActivity.A0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.g0) {
                        evbVar.b(kh6.M0(privacyControlActivity.getUserConfig().p() ? 2131746481 : 2131746482, null), false);
                        lxb.X(evbVar.getTextView(), nwb.n6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.J.size() != 0 ? kh6.G(E(this.d.J), "Users", new Object[0]) : kh6.M0(2131751119, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.G;
            byte b3 = privacyControlActivity4.K;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.J;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? kh6.a0(null, null, 2131746435, new Object[0]) : kh6.a0(null, null, 2131746434, G2);
            }
            int i22 = this.d.E;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                evbVar.c(kh6.M0(2131748026, null), G2, false, false);
            } else {
                evbVar.c(kh6.M0(2131748027, null), G2, false, false);
            }
            if (this.d.E == 12) {
                evbVar.setEnabled(!r0.y0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            wtb wtbVar = (wtb) ig9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.S) {
                wtbVar.setText(kh6.M0(2131746418, null));
            } else {
                if (i == privacyControlActivity5.R) {
                    int i23 = privacyControlActivity5.E;
                    if (i23 == 10) {
                        String M0 = kh6.M0(2131746476, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        wtbVar.setText(bm.Q2(M0, -1, 0, new Runnable(this) { // from class: mv8
                            public final /* synthetic */ pv8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                pv8 pv8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        pv8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = pv8Var.d;
                                        privacyControlActivity6.showDialog((vy0) dk.l(privacyControlActivity6.getParentActivity(), kh6.M0(2131751196, null), kh6.M0(2131751201, null), null, new nv8(pv8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        wtbVar.setText(kh6.M0(2131746425, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    wtbVar.setText(bm.G2(bm.Q2(kh6.M0(2131746525, null), -1, 0, new Runnable(this) { // from class: mv8
                        public final /* synthetic */ pv8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            pv8 pv8Var = this.b;
                            switch (b5) {
                                case 0:
                                    pv8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = pv8Var.d;
                                    privacyControlActivity6.showDialog((vy0) dk.l(privacyControlActivity6.getParentActivity(), kh6.M0(2131751196, null), kh6.M0(2131751201, null), null, new nv8(pv8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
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
                                wtbVar.setText(kh6.M0(2131746455, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new r1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) kh6.M0(2131746457, null)).append((CharSequence) "\n\n").append((CharSequence) kh6.M0(2131746454, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                wtbVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            wtbVar.setText(kh6.M0(2131746502, null));
                        } else if (i24 == 4) {
                            wtbVar.setText(kh6.M0(2131746444, null));
                        } else if (i24 == 9) {
                            wtbVar.setText(kh6.M0(2131746533, null));
                        } else if (i24 == 14) {
                            wtbVar.setText(kh6.M0(2131746470, null));
                        } else if (i24 == 11) {
                            wtbVar.setText(kh6.M0(2131746527, null));
                        } else if (i24 == 12) {
                            wtbVar.setText(kh6.M0(2131746496, null));
                        } else if (i24 == 3) {
                            wtbVar.setText(kh6.M0(2131746516, null));
                        } else if (i24 == 2) {
                            wtbVar.setText(kh6.M0(2131742370, null));
                        } else if (i24 == 1) {
                            wtbVar.setText(kh6.M0(2131742372, null));
                        } else {
                            wtbVar.setText(kh6.M0(2131751643, null));
                        }
                    } else if (i == privacyControlActivity6.W) {
                        int i25 = privacyControlActivity6.E;
                        if (i25 == 6) {
                            wtbVar.setText(kh6.M0(2131746456, null));
                        } else if (i25 == 5) {
                            wtbVar.setText(kh6.M0(2131746501, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.K;
                            if (b5 == 2) {
                                wtbVar.setText(bm.V2(kh6.M0(2131746441, null)));
                            } else if (b5 == 0) {
                                wtbVar.setText(bm.V2(kh6.M0(2131746443, null)));
                            } else {
                                wtbVar.setText(kh6.M0(2131746442, null));
                            }
                        } else if (i25 == 3) {
                            wtbVar.setText(kh6.M0(2131751641, null));
                        } else if (i25 == 9) {
                            wtbVar.setText(kh6.M0(2131746534, null));
                        } else if (i25 == 14) {
                            wtbVar.setText(kh6.M0(2131746471, null));
                        } else if (i25 == 11) {
                            wtbVar.setText(kh6.M0(2131746526, null));
                        } else if (i25 == 2) {
                            wtbVar.setText(kh6.M0(2131751644, null));
                        } else if (i25 == 1) {
                            wtbVar.setText(kh6.M0(2131751639, null));
                        } else if (i25 == 12) {
                            wtbVar.setText(kh6.M0(2131751640, null));
                        } else if (i25 == 8) {
                            wtbVar.setText(kh6.M0(2131746424, null));
                        } else if (i25 == 10) {
                            wtbVar.setText(kh6.M0(2131746415, null));
                        } else {
                            wtbVar.setText(kh6.M0(2131751638, null));
                        }
                    } else if (i == privacyControlActivity6.b0) {
                        wtbVar.setText(kh6.M0(2131746932, null));
                    } else if (i == privacyControlActivity6.f0) {
                        wtbVar.setText(kh6.M0(2131749050, null));
                    } else if (i == privacyControlActivity6.h0) {
                        wtbVar.setText(kh6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746479 : 2131746480, null));
                    } else if (i == privacyControlActivity6.l0) {
                        float f = privacyControlActivity6.getMessagesController().n4.T1.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        wtbVar.setText(kh6.a0(null, null, 2131746413, fc.J0(this.d.getMessagesController().n4.T1.f()), String.valueOf(((int) (((privacyControlActivity7.N * f) / 1000.0d) * privacyControlActivity7.getMessagesController().n4.D3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.m0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        wo2 wo2Var = new wo2(R.drawable.msg_input_gift, 0);
                        wo2Var.I = 0.583f;
                        wo2Var.J = 0.583f;
                        spannableString2.setSpan(wo2Var, 0, 1, 33);
                        wtbVar.setText(kh6.V(null, null, 2131746494, spannableString2));
                    } else if (i == privacyControlActivity6.s0) {
                        wtbVar.setText(kh6.M0(2131746490, null));
                    }
                }
            }
            lxb.h(nwb.a7, null, wtbVar);
            return;
        }
        if (i15 == 2) {
            zk5 zk5Var = (zk5) ig9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.P) {
                if (i == privacyControlActivity8.T) {
                    if (privacyControlActivity8.E == 10) {
                        zk5Var.setText(kh6.M0(2131746416, null));
                        return;
                    } else {
                        zk5Var.setText(kh6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.c0) {
                    zk5Var.setText(kh6.M0(2131746466, null));
                    return;
                }
                if (i == privacyControlActivity8.X) {
                    zk5Var.setText(kh6.M0(2131746452, null));
                    return;
                }
                if (i == privacyControlActivity8.j0) {
                    zk5Var.setText(kh6.M0(2131746414, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    zk5Var.setText(kh6.M0(2131746491, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.E;
            if (i26 == 6) {
                zk5Var.setText(kh6.M0(2131746453, null));
                return;
            }
            if (i26 == 5) {
                zk5Var.setText(kh6.M0(2131746498, null));
                return;
            }
            if (i26 == 4) {
                zk5Var.setText(kh6.M0(2131746440, null));
                return;
            }
            if (i26 == 9) {
                zk5Var.setText(kh6.M0(2131746532, null));
                return;
            }
            if (i26 == 14) {
                zk5Var.setText(kh6.M0(2131746469, null));
                return;
            }
            if (i26 == 3) {
                zk5Var.setText(kh6.M0(2131747420, null));
                return;
            }
            if (i26 == 2) {
                zk5Var.setText(kh6.M0(2131742371, null));
                return;
            }
            if (i26 == 1) {
                zk5Var.setText(kh6.M0(2131742373, null));
                return;
            }
            if (i26 == 8) {
                zk5Var.setText(kh6.M0(2131746422, null));
                return;
            }
            if (i26 == 10) {
                zk5Var.setText(kh6.M0(2131746475, null));
                return;
            }
            if (i26 == 11) {
                zk5Var.setText(kh6.M0(2131746522, null));
                return;
            } else if (i26 == 12) {
                zk5Var.setText(kh6.M0(2131746493, null));
                return;
            } else {
                zk5Var.setText(kh6.M0(2131748747, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    mva mvaVar = (mva) ig9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = mva.a(new int[]{1, 10, 50, 100, dv7.d3, dv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().n4.S1.f());
                        p68 p68Var = new p68(this, (byte) 16);
                        lva lvaVar = new lva();
                        lvaVar.c = a;
                        lvaVar.d = (byte) 20;
                        lvaVar.e = p68Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        mvaVar.d((int) Utilities.k(privacyControlActivity9.N, privacyControlActivity9.getMessagesController().n4.S1.f(), 1L), lvaVar, new nv8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            ktb ktbVar = (ktb) ig9Var.a;
            ktbVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                ktbVar.f(kh6.M0(2131749051, null), this.d.D0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                ktbVar.f(kh6.M0(2131746495, null), this.d.F0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.n0) {
                ktbVar.f(kh6.M0(2131746486, null), this.d.H0, true);
                if (!this.d.getUserConfig().p() && this.d.H0) {
                    i16 = R.drawable.permission_locked;
                }
                ktbVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.o0) {
                ktbVar.f(kh6.M0(2131746489, null), this.d.J0, true);
                if (!this.d.getUserConfig().p() && this.d.J0) {
                    i17 = R.drawable.permission_locked;
                }
                ktbVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.p0) {
                ktbVar.f(kh6.M0(2131746487, null), this.d.L0, true);
                if (!this.d.getUserConfig().p() && this.d.L0) {
                    i18 = R.drawable.permission_locked;
                }
                ktbVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.q0) {
                ktbVar.f(kh6.M0(2131746492, null), this.d.N0, true);
                if (!this.d.getUserConfig().p() && this.d.N0) {
                    i19 = R.drawable.permission_locked;
                }
                ktbVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                ktbVar.f(kh6.M0(2131746488, null), this.d.P0, false);
                if (!this.d.getUserConfig().p() && this.d.P0) {
                    i20 = R.drawable.permission_locked;
                }
                ktbVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        pa9 pa9Var = (pa9) ig9Var.a;
        pa9Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.Q) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.i0) {
                        if (i == privacyControlActivity12.Z) {
                            pa9Var.c(kh6.M0(2131748764, null), this.d.L == 1, false);
                        } else if (i == privacyControlActivity12.Y) {
                            pa9Var.c(kh6.M0(2131748754, null), this.d.L == 0, true);
                        }
                        if (this.d.E != 12) {
                            pa9Var.b(null, !r0.y0());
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
                pa9Var.c(kh6.M0(2131747419, null), this.d.K == 0, true);
            } else {
                pa9Var.c(kh6.M0(2131748754, null), this.d.K == 0, true);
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
                    String M02 = kh6.M0(2131747424, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.K == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    pa9Var.c(M02, z, (i10 == -1 && this.d.i0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = kh6.M0(2131746477, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.K == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    pa9Var.c(M03, z2, (i9 == -1 && this.d.i0 == -1) ? false : true);
                } else {
                    String M04 = kh6.M0(2131748764, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.K == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    pa9Var.c(M04, z3, (i8 == -1 && this.d.i0 == -1) ? false : true);
                }
            }
            pa9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.E;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.i0;
            int i28 = privacyControlActivity13.E;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    pa9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                pa9Var.c(kh6.M0(2131746419, null), this.d.K == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.E == 10) {
                        if (!privacyControlActivity18.getMessagesController().n4.y2.f) {
                        }
                    }
                    if (this.d.E != 3) {
                        pa9Var.c(kh6.M0(2131747417, null), this.d.K == 1, false);
                    } else {
                        pa9Var.c(kh6.M0(2131748751, null), this.d.K == 1, false);
                    }
                }
                pa9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.E != 3) {
                }
            }
        }
        if (this.d.E != 12) {
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                evb evbVar = new evb(context);
                evbVar.setCanDisable(true);
                view = evbVar;
                break;
            case 1:
                view = new wtb(context);
                break;
            case 2:
                view = new zk5(context);
                break;
            case 3:
                view = new pa9(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new ska(context, (op9) null);
                break;
            case 6:
                gtb gtbVar = new gtb(privacyControlActivity.getParentActivity());
                privacyControlActivity.w0 = gtbVar;
                if (privacyControlActivity.z0 == null) {
                    gtbVar.o(R.drawable.msg_addphoto, kh6.a0(null, null, 2131745181, new Object[0]), false);
                } else {
                    gtbVar.o(R.drawable.msg_addphoto, kh6.a0("UpdatePhotoForRest", null, 2131743405, new Object[0]), true);
                }
                privacyControlActivity.w0.setBackgroundDrawable(nwb.M0(false));
                privacyControlActivity.w0.g(nwb.v6, nwb.u6);
                privacyControlActivity.v0 = new ia9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
                privacyControlActivity.w0.e.setTranslationX(-bm.M(8.0f));
                privacyControlActivity.w0.e.setAnimation(privacyControlActivity.v0);
                view = privacyControlActivity.w0;
                break;
            case 7:
                privacyControlActivity.x0 = new lf0(privacyControlActivity.getParentActivity());
                privacyControlActivity.y0 = new gw2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.z0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.A0;
                    lf0 lf0Var = privacyControlActivity.x0;
                    if (photo != null) {
                        ws5 i4 = ws5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        lf0Var.n(i4, "50_50", null, njc.h(i3).f());
                    } else {
                        ws5 e = ws5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        lf0Var.n(e, "50_50", null, njc.h(i2).f());
                    }
                }
                privacyControlActivity.y0.addView(privacyControlActivity.x0, k1f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.y0.k(kh6.M0(2131745955, null), false);
                privacyControlActivity.y0.getImageView().setVisibility(0);
                privacyControlActivity.y0.setBackgroundDrawable(nwb.M0(false));
                gw2 gw2Var = privacyControlActivity.y0;
                int i5 = nwb.p7;
                gw2Var.g(i5, i5);
                view = privacyControlActivity.y0;
                break;
            case 8:
                iwbVar = ((e) privacyControlActivity).resourceProvider;
                view = new ktb(context, iwbVar);
                break;
            case 9:
                iwbVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new mva(context, iwbVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                iwbVar3 = ((e) privacyControlActivity).resourceProvider;
                l61 l61Var = new l61(iwbVar3, context, true);
                l61Var.setRoundRadius(24);
                wo2 wo2Var = new wo2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131746420, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                l61Var.i(spannableStringBuilder, false, true);
                l61Var.setOnClickListener(new zt8(this, (byte) 2));
                frameLayout.addView(l61Var, k1f.d(-1, 48.0f, dv7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new re9(view);
    }
}
