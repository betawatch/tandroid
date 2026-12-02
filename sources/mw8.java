// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mw8 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public mw8(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, md] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // d6
    public final void b(int i) {
        long j;
        int i2;
        ?? r6;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        qma qmaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                qw8 qw8Var = profileActivity.O;
                if (qw8Var == null || (qmaVar = qw8Var.L0) == null || !qmaVar.o0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.F3();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.R2(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                yv2 yv2Var = new yv2(bundle, profileActivity.A0);
                yv2Var.P = new fv8(profileActivity, X1);
                profileActivity.presentFragment(yv2Var);
                return;
            }
            if (i == 3) {
                Bundle j2 = jg4.j(3, "onlySelect", "dialogsType", true);
                j2.putString("selectAlertString", pf6.M0(2131745345, null));
                j2.putString("selectAlertStringGroup", pf6.M0(2131745346, null));
                rl3 rl3Var = new rl3(j2);
                rl3Var.E2 = profileActivity;
                profileActivity.presentFragment(rl3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new yv2(bundle2, profileActivity.A0));
                return;
            }
            if (i == 5) {
                TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X12 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                String M0 = pf6.M0(2131751509, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131754088, null);
                alertDialog$Builder.j(pf6.M0(2131751555, null), new md8((Object) this, (Object) X12, (byte) 13));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                profileActivity.showDialog(pdVar);
                TextView textView = (TextView) pdVar.c(-1);
                if (textView != null) {
                    vub.X(textView, xtb.q7, profileActivity.A0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.L2(false);
                return;
            }
            if (i == 45) {
                profileActivity.L2(true);
                return;
            }
            byte b2 = 12;
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new dq8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                stb stbVar = profileActivity.A0;
                rj8 rj8Var = new rj8(this, b2);
                Pattern pattern = qj.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    ky0 h = dn9.h(1, null, context, false);
                    xx0 xx0Var = h.w0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    o79 o79Var = new o79(context);
                    linearLayout.addView(o79Var, tye.t(es7.u1, es7.u1, 17, 0, 21, 0, 11));
                    o79Var.f(R.raw.raised_hand, es7.u1, es7.u1, null);
                    o79Var.setAutoRepeat(false);
                    o79Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(ol.o());
                    textView2.setGravity(17);
                    textView2.setText(pf6.M0(2131751379, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = xtb.G6;
                    vub.X(textView2, i12, stbVar);
                    linearLayout.addView(textView2, tye.t(-1, -2, 17, 20, 0, 20, 14));
                    eq8 eq8Var = new eq8(context, stbVar);
                    eq8Var.a.l(pf6.M0(2131751378, null), false);
                    eq8Var.b.setText(pf6.M0(2131751375, null));
                    eq8Var.d.setVisibility(8);
                    ImageView imageView = eq8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    vub.s(imageView, i12, stbVar, mode);
                    linearLayout.addView(eq8Var, tye.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    eq8 eq8Var2 = new eq8(context, stbVar);
                    eq8Var2.a.l(pf6.M0(2131751377, null), false);
                    eq8Var2.b.setText(pf6.M0(2131751374, null));
                    eq8Var2.d.setVisibility(8);
                    ImageView imageView2 = eq8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    vub.s(imageView2, i12, stbVar, mode);
                    linearLayout.addView(eq8Var2, tye.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    eq8 eq8Var3 = new eq8(context, stbVar);
                    eq8Var3.a.l(pf6.M0(2131751376, null), false);
                    eq8Var3.b.setText(pf6.M0(2131751373, null));
                    eq8Var3.d.setVisibility(8);
                    ImageView imageView3 = eq8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    vub.s(imageView3, i12, stbVar, mode);
                    linearLayout.addView(eq8Var3, tye.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    a61 a61Var = new a61(stbVar, context, true);
                    a61Var.setOnClickListener(new t(zArr, xx0Var, (byte) 16));
                    a61Var.f();
                    a61Var.i(pf6.M0(2131751380, null), false, true);
                    linearLayout.addView(a61Var, tye.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.N = linearLayout;
                    h.show();
                    h.n(new lg2(zArr, rj8Var, (byte) 23));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().q5(profileActivity.e1, 0, false, new eq2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = pf6.J0(1, "DeleteTopics");
                pd pdVar2 = alertDialog$Builder2.a;
                pdVar2.S = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic f = zg7.s1(i10).h4.f(profileActivity.f1, profileActivity.g1);
                final byte b3 = 0;
                pdVar2.U = pf6.a0("DeleteSelectedTopic", null, 2131751455, f == null ? "topic" : f.title);
                alertDialog$Builder2.j(pf6.M0(2131751555, null), new md(this) { // from class: kw8
                    public final /* synthetic */ mw8 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // md
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void n(pd pdVar3, int i13) {
                        ro5 ro5Var;
                        ro5 ro5Var2;
                        ro5 ro5Var3;
                        ro5 ro5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        ig7 ig7Var;
                        TLRPC.Photo photo;
                        byte b4 = b3;
                        mw8 mw8Var = this.b;
                        switch (b4) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = mw8Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                profileActivity2.J1 = (byte) 0;
                                ro5Var = ((e) profileActivity2).parentLayout;
                                if (ro5Var != null) {
                                    ro5Var2 = ((e) profileActivity2).parentLayout;
                                    if (ro5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < ro5Var3.getFragmentStack().size(); i16++) {
                                            ro5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) ro5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof bw1) && ((bw1) eVar).c() == profileActivity2.g1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new b41(m21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, pf6.J0(1, "TopicsDeleted")).j();
                                }
                                pdVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = mw8Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (zg7.s1(i14).w2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.j1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = mw8Var.b;
                                int realPosition = profileActivity4.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.w2;
                                if (profileActivity4.J2 == null || realPosition != 0) {
                                    if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().l2(userFull, true);
                                        profileActivity4.e4(false);
                                    }
                                    if (profileActivity4.o0.getRealCount() == 1) {
                                        profileActivity4.t3(true);
                                    }
                                    if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize x = qe4.x(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize x2 = qe4.x(F2.sizes, 1000, false, null, false);
                                            if (x != null && x2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                        }
                                        profileActivity4.getMessagesController().j0(null);
                                    } else {
                                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                        tL_inputPhoto.id = F.id;
                                        tL_inputPhoto.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        tL_inputPhoto.file_reference = bArr;
                                        if (bArr == null) {
                                            tL_inputPhoto.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                        pj7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.c(new gi7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                    }
                                    sv8 sv8Var = profileActivity4.o0;
                                    ArrayList arrayList2 = sv8Var.Y0;
                                    ArrayList arrayList3 = sv8Var.W0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (ig7Var = sv8Var.T0) == null) {
                                            arrayList3.remove(realPosition);
                                            sv8Var.V0.remove(realPosition);
                                            sv8Var.U0.remove(realPosition);
                                            sv8Var.X0.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            sv8Var.Z0.remove(realPosition);
                                            sv8Var.a1.remove(realPosition);
                                            sv8Var.b1.remove(realPosition);
                                            sv8Var.e1.delete(realPosition);
                                            sv8Var.c1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                sv8Var.Q0 = (dr5) arrayList2.get(0);
                                                sv8Var.R0 = null;
                                                sv8Var.S0 = null;
                                            }
                                            sv8Var.E0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            ig7Var.e(photo2.id);
                                            z = true;
                                        }
                                    }
                                    if (z || profileActivity4.o0.getRealCount() <= 0) {
                                        profileActivity4.o0.setVisibility(8);
                                        profileActivity4.f0.setForegroundAlpha(1.0f);
                                        profileActivity4.Y.setVisibility(0);
                                        profileActivity4.I0 = true;
                                        View m = profileActivity4.c.m(0);
                                        if (m != null) {
                                            profileActivity4.a.A0(0, m.getTop() - profileActivity4.d2(), j63.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.r0.a();
                                    if (profileActivity4.p6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                    }
                                    profileActivity4.p2 = (ol.P1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || ol.B1()) ? false : true;
                                    profileActivity4.J2 = null;
                                    profileActivity4.K2 = null;
                                    sv8 sv8Var2 = profileActivity4.o0;
                                    sv8Var2.I0 = true;
                                    sv8Var2.L0 = profileActivity4.L2;
                                    sv8Var2.r1 = null;
                                    sv8Var2.s1 = null;
                                    sv8Var2.setCreateThumbFromParent(false);
                                    profileActivity4.e4(true);
                                    profileActivity4.C3(false, true);
                                    es7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = zg7.s5;
                                    notificationCenter.k(2, Integer.valueOf(zg7.s5));
                                    profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(pf6.M0(2131752562, null), new zf8((byte) 5));
                pdVar2.show();
                TextView textView3 = (TextView) pdVar2.c(-1);
                if (textView3 != null) {
                    vub.X(textView3, xtb.q7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                yg9.A0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.q1) {
                    profileActivity.presentFragment(w3c.f0(profileActivity.f1, profileActivity.g1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j3 = profileActivity.f1;
                if (j3 != 0) {
                    bundle3.putLong("chat_id", j3);
                } else if (profileActivity.s2) {
                    bundle3.putLong("user_id", profileActivity.e1);
                }
                ua2 ua2Var = new ua2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    ua2Var.q0(chatFull);
                } else {
                    ua2Var.r0(profileActivity.w2);
                }
                profileActivity.presentFragment(ua2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X13 != null) {
                    Bundle j4 = jg4.j(2, "onlySelect", "dialogsType", true);
                    j4.putBoolean("resetDelegate", false);
                    j4.putBoolean("closeFragment", false);
                    rl3 rl3Var2 = new rl3(j4);
                    rl3Var2.E2 = new o98((Object) this, (Object) X13, (Object) rl3Var2, (byte) 3);
                    profileActivity.presentFragment(rl3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.W2();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.E2 != null) {
                        j = uh3.E(r0.id);
                    } else {
                        j = profileActivity.e1;
                        if (j == 0) {
                            long j5 = profileActivity.f1;
                            if (j5 == 0) {
                                return;
                            } else {
                                j = -j5;
                            }
                        }
                    }
                    hw6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = hw6.U1;
                    mediaDataController.z0(j, 0, null);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            }
            if (i != 15) {
                i2 = 16;
                if (i != 16) {
                    if (i == 17) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("chat_id", profileActivity.f1);
                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle4.putBoolean("open_search", true);
                        rh2 rh2Var = new rh2(bundle4);
                        rh2Var.B0(profileActivity.v2);
                        profileActivity.presentFragment(rh2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.Z2();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(p7b.e0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.c3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.T2();
                        return;
                    }
                    if (i == 48) {
                        k0d k0dVar = new k0d(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)));
                        k0dVar.g0 = true;
                        profileActivity.presentFragment(k0dVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle j6 = ny6.j(2, TeXSymbolParser.TYPE_ATTR);
                        j6.putLong("dialog_id", -profileActivity.f1);
                        dq6 dq6Var = new dq6(j6, null);
                        dq6Var.c = profileActivity.v2;
                        profileActivity.presentFragment(dq6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M02 = pf6.M0(2131754063, null);
                        pd pdVar3 = alertDialog$Builder3.a;
                        pdVar3.S = M02;
                        pdVar3.U = pf6.M0(2131754064, null);
                        alertDialog$Builder3.j(pf6.M0(2131744558, null), new md(this) { // from class: kw8
                            public final /* synthetic */ mw8 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // md
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void n(pd pdVar32, int i13) {
                                ro5 ro5Var;
                                ro5 ro5Var2;
                                ro5 ro5Var3;
                                ro5 ro5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                ig7 ig7Var;
                                TLRPC.Photo photo;
                                byte b4 = b;
                                mw8 mw8Var = this.b;
                                switch (b4) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = mw8Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                        profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                        profileActivity2.J1 = (byte) 0;
                                        ro5Var = ((e) profileActivity2).parentLayout;
                                        if (ro5Var != null) {
                                            ro5Var2 = ((e) profileActivity2).parentLayout;
                                            if (ro5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < ro5Var3.getFragmentStack().size(); i16++) {
                                                    ro5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) ro5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof bw1) && ((bw1) eVar).c() == profileActivity2.g1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new b41(m21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, pf6.J0(1, "TopicsDeleted")).j();
                                        }
                                        pdVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = mw8Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (zg7.s1(i14).w2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.j1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = mw8Var.b;
                                        int realPosition = profileActivity4.o0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.w2;
                                        if (profileActivity4.J2 == null || realPosition != 0) {
                                            if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().l2(userFull, true);
                                                profileActivity4.e4(false);
                                            }
                                            if (profileActivity4.o0.getRealCount() == 1) {
                                                profileActivity4.t3(true);
                                            }
                                            if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize x = qe4.x(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize x2 = qe4.x(F2.sizes, 1000, false, null, false);
                                                    if (x != null && x2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                                    }
                                                } else {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                }
                                                profileActivity4.getMessagesController().j0(null);
                                            } else {
                                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                tL_inputPhoto.id = F.id;
                                                tL_inputPhoto.access_hash = F.access_hash;
                                                byte[] bArr = F.file_reference;
                                                tL_inputPhoto.file_reference = bArr;
                                                if (bArr == null) {
                                                    tL_inputPhoto.file_reference = new byte[0];
                                                }
                                                profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                                pj7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.c(new gi7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                            }
                                            sv8 sv8Var = profileActivity4.o0;
                                            ArrayList arrayList2 = sv8Var.Y0;
                                            ArrayList arrayList3 = sv8Var.W0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (ig7Var = sv8Var.T0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    sv8Var.V0.remove(realPosition);
                                                    sv8Var.U0.remove(realPosition);
                                                    sv8Var.X0.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    sv8Var.Z0.remove(realPosition);
                                                    sv8Var.a1.remove(realPosition);
                                                    sv8Var.b1.remove(realPosition);
                                                    sv8Var.e1.delete(realPosition);
                                                    sv8Var.c1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        sv8Var.Q0 = (dr5) arrayList2.get(0);
                                                        sv8Var.R0 = null;
                                                        sv8Var.S0 = null;
                                                    }
                                                    sv8Var.E0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    ig7Var.e(photo2.id);
                                                    z = true;
                                                }
                                            }
                                            if (z || profileActivity4.o0.getRealCount() <= 0) {
                                                profileActivity4.o0.setVisibility(8);
                                                profileActivity4.f0.setForegroundAlpha(1.0f);
                                                profileActivity4.Y.setVisibility(0);
                                                profileActivity4.I0 = true;
                                                View m = profileActivity4.c.m(0);
                                                if (m != null) {
                                                    profileActivity4.a.A0(0, m.getTop() - profileActivity4.d2(), j63.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.r0.a();
                                            if (profileActivity4.p6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                            }
                                            profileActivity4.p2 = (ol.P1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || ol.B1()) ? false : true;
                                            profileActivity4.J2 = null;
                                            profileActivity4.K2 = null;
                                            sv8 sv8Var2 = profileActivity4.o0;
                                            sv8Var2.I0 = true;
                                            sv8Var2.L0 = profileActivity4.L2;
                                            sv8Var2.r1 = null;
                                            sv8Var2.s1 = null;
                                            sv8Var2.setCreateThumbFromParent(false);
                                            profileActivity4.e4(true);
                                            profileActivity4.C3(false, true);
                                            es7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = zg7.s5;
                                            notificationCenter.k(2, Integer.valueOf(zg7.s5));
                                            profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(pf6.M0(2131752562, null), null);
                        profileActivity.showDialog(pdVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        uu0.l(i9, profileActivity.e1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || d21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            sv8 sv8Var = profileActivity.o0;
                            dr5 D = sv8Var.D(sv8Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                qe4.H(i8);
                                File L = qe4.L(D.f, z ? "mp4" : null, true, true);
                                if (z && !L.exists()) {
                                    L = new File(qe4.A(0), qe4.s("mp4", D.f));
                                }
                                if (L.exists()) {
                                    MediaController.f0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new sa((byte) 5, this, z));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i == 30) {
                        profileActivity.presentFragment(new UserInfoActivity());
                        return;
                    }
                    if (i == 40) {
                        h98 h98Var = new h98();
                        h98Var.I = profileActivity;
                        profileActivity.presentFragment(h98Var);
                        return;
                    }
                    if (i == 42) {
                        if (ol.g(profileActivity.getMessagesController().N2 + "/" + mhc.p(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))))) {
                            b41.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new wf1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new vl6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (zg7.s1(i3).w2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.o0.getRealPosition();
                            dr5 D2 = profileActivity.o0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                qe4.H(i4);
                                Drawable[] drawableArr = PhotoViewer.e9;
                                File L2 = qe4.L(D2.f, PhotoViewer.o0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    dr5 G = profileActivity.o0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    qe4.H(i5);
                                    str = qe4.L(G == null ? null : G.f, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.r0.p(L2.getAbsolutePath(), str, r9);
                                return;
                            }
                            return;
                        }
                        if (i != 35) {
                            if (i == 36) {
                                profileActivity.Y2();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        sv8 sv8Var2 = profileActivity.o0;
                        dr5 D3 = sv8Var2.D(sv8Var2.getRealPosition());
                        if (D3 != null) {
                            byte b4 = D3.p;
                            pd pdVar4 = alertDialog$Builder4.a;
                            if (b4 == 2) {
                                r6 = 0;
                                pdVar4.S = pf6.M0(2131754068, null);
                                pdVar4.U = pf6.M0(2131754070, null);
                            } else {
                                r6 = 0;
                                pdVar4.S = pf6.M0(2131754079, null);
                                pdVar4.U = pf6.M0(2131754081, null);
                            }
                            final byte b5 = 2;
                            alertDialog$Builder4.j(pf6.M0(2131751555, r6), new md(this) { // from class: kw8
                                public final /* synthetic */ mw8 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // md
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void n(pd pdVar32, int i13) {
                                    ro5 ro5Var;
                                    ro5 ro5Var2;
                                    ro5 ro5Var3;
                                    ro5 ro5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    ig7 ig7Var;
                                    TLRPC.Photo photo;
                                    byte b42 = b5;
                                    mw8 mw8Var = this.b;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = mw8Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                            profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                            profileActivity2.J1 = (byte) 0;
                                            ro5Var = ((e) profileActivity2).parentLayout;
                                            if (ro5Var != null) {
                                                ro5Var2 = ((e) profileActivity2).parentLayout;
                                                if (ro5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < ro5Var3.getFragmentStack().size(); i16++) {
                                                        ro5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) ro5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof bw1) && ((bw1) eVar).c() == profileActivity2.g1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new b41(m21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, pf6.J0(1, "TopicsDeleted")).j();
                                            }
                                            pdVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = mw8Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (zg7.s1(i14).w2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.j1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = mw8Var.b;
                                            int realPosition2 = profileActivity4.o0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.o0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.w2;
                                            if (profileActivity4.J2 == null || realPosition2 != 0) {
                                                if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().l2(userFull, true);
                                                    profileActivity4.e4(false);
                                                }
                                                if (profileActivity4.o0.getRealCount() == 1) {
                                                    profileActivity4.t3(true);
                                                }
                                                if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize x = qe4.x(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize x2 = qe4.x(F2.sizes, 1000, false, null, false);
                                                        if (x != null && x2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                                        }
                                                    } else {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                    }
                                                    profileActivity4.getMessagesController().j0(null);
                                                } else {
                                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                    tL_inputPhoto.id = F.id;
                                                    tL_inputPhoto.access_hash = F.access_hash;
                                                    byte[] bArr = F.file_reference;
                                                    tL_inputPhoto.file_reference = bArr;
                                                    if (bArr == null) {
                                                        tL_inputPhoto.file_reference = new byte[0];
                                                    }
                                                    profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                                    pj7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.c(new gi7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                                }
                                                sv8 sv8Var3 = profileActivity4.o0;
                                                ArrayList arrayList2 = sv8Var3.Y0;
                                                ArrayList arrayList3 = sv8Var3.W0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (ig7Var = sv8Var3.T0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        sv8Var3.V0.remove(realPosition2);
                                                        sv8Var3.U0.remove(realPosition2);
                                                        sv8Var3.X0.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        sv8Var3.Z0.remove(realPosition2);
                                                        sv8Var3.a1.remove(realPosition2);
                                                        sv8Var3.b1.remove(realPosition2);
                                                        sv8Var3.e1.delete(realPosition2);
                                                        sv8Var3.c1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            sv8Var3.Q0 = (dr5) arrayList2.get(0);
                                                            sv8Var3.R0 = null;
                                                            sv8Var3.S0 = null;
                                                        }
                                                        sv8Var3.E0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        ig7Var.e(photo2.id);
                                                        z2 = true;
                                                    }
                                                }
                                                if (z2 || profileActivity4.o0.getRealCount() <= 0) {
                                                    profileActivity4.o0.setVisibility(8);
                                                    profileActivity4.f0.setForegroundAlpha(1.0f);
                                                    profileActivity4.Y.setVisibility(0);
                                                    profileActivity4.I0 = true;
                                                    View m = profileActivity4.c.m(0);
                                                    if (m != null) {
                                                        profileActivity4.a.A0(0, m.getTop() - profileActivity4.d2(), j63.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.r0.a();
                                                if (profileActivity4.p6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                                }
                                                profileActivity4.p2 = (ol.P1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || ol.B1()) ? false : true;
                                                profileActivity4.J2 = null;
                                                profileActivity4.K2 = null;
                                                sv8 sv8Var22 = profileActivity4.o0;
                                                sv8Var22.I0 = true;
                                                sv8Var22.L0 = profileActivity4.L2;
                                                sv8Var22.r1 = null;
                                                sv8Var22.s1 = null;
                                                sv8Var22.setCreateThumbFromParent(false);
                                                profileActivity4.e4(true);
                                                profileActivity4.C3(false, true);
                                                es7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = zg7.s5;
                                                notificationCenter.k(2, Integer.valueOf(zg7.s5));
                                                profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(pf6.M0(2131752562, r6), r6);
                            profileActivity.showDialog(pdVar4);
                            TextView textView4 = (TextView) pdVar4.c(-1);
                            if (textView4 != null) {
                                vub.X(textView4, xtb.q7, profileActivity.A0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.o0.getRealPosition();
                    TLRPC.Photo F = profileActivity.o0.F(realPosition2);
                    if (F != null) {
                        sv8 sv8Var3 = profileActivity.o0;
                        ArrayList arrayList = sv8Var3.c1;
                        ArrayList arrayList2 = sv8Var3.b1;
                        ArrayList arrayList3 = sv8Var3.a1;
                        ArrayList arrayList4 = sv8Var3.Z0;
                        ArrayList arrayList5 = sv8Var3.X0;
                        ArrayList arrayList6 = sv8Var3.V0;
                        ArrayList arrayList7 = sv8Var3.Y0;
                        ArrayList arrayList8 = sv8Var3.W0;
                        ig7 ig7Var = sv8Var3.T0;
                        if (ig7Var != null) {
                            ig7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            sv8Var3.d1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = sv8Var3.U0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            dr5 dr5Var = (dr5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, dr5Var);
                            dr5 dr5Var2 = (dr5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, dr5Var2);
                            dr5 dr5Var3 = (dr5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, dr5Var3);
                            jjc jjcVar = (jjc) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, jjcVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f2 = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f2);
                            sv8Var3.Q0 = (dr5) arrayList7.get(0);
                        }
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        ygc userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ts8(this, userConfig, F, (byte) 5));
                        profileActivity.M.m(profileActivity.e1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize x = qe4.x(F.sizes, 800, false, null, false);
                        if (X14 != null) {
                            TLRPC.PhotoSize x2 = qe4.x(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = X14.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = x2.location;
                            userProfilePhoto.photo_big = x.location;
                            userConfig.v(X14);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            es7.f(i7).k(es7.j0, new Object[0]);
                            profileActivity.e4(true);
                        }
                        sv8 sv8Var4 = profileActivity.o0;
                        sv8Var4.E0.g();
                        sv8Var4.L();
                        return;
                    }
                    return;
                }
            } else {
                i2 = 16;
            }
            profileActivity.S2(i == i2);
        }
    }
}
