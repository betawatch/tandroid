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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ru8 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public ru8(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [fd, java.lang.String] */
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
        vka vkaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                vu8 vu8Var = profileActivity.O;
                if (vu8Var == null || (vkaVar = vu8Var.L0) == null || !vkaVar.o0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.E3();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.Q2(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                mu2 mu2Var = new mu2(bundle, profileActivity.A0);
                mu2Var.P = new kt8(profileActivity, X1);
                profileActivity.presentFragment(mu2Var);
                return;
            }
            if (i == 3) {
                Bundle j2 = se4.j(3, "onlySelect", "dialogsType", true);
                j2.putString("selectAlertString", xd6.M0(2131745350, null));
                j2.putString("selectAlertStringGroup", xd6.M0(2131745351, null));
                gk3 gk3Var = new gk3(j2);
                gk3Var.E2 = profileActivity;
                profileActivity.presentFragment(gk3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new mu2(bundle2, profileActivity.A0));
                return;
            }
            if (i == 5) {
                TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X12 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                String M0 = xd6.M0(2131751509, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131754088, null);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new rb8((Object) this, (Object) X12, (byte) 13));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                profileActivity.showDialog(idVar);
                TextView textView = (TextView) idVar.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, profileActivity.A0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.K2(false);
                return;
            }
            if (i == 45) {
                profileActivity.K2(true);
                return;
            }
            byte b2 = 9;
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new io8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                trb trbVar = profileActivity.A0;
                hk8 hk8Var = new hk8(this, b2);
                Pattern pattern = jj.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    nx0 h = jl9.h(1, null, context, false);
                    ax0 ax0Var = h.y0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    s59 s59Var = new s59(context);
                    linearLayout.addView(s59Var, rwe.t(lq7.u1, lq7.u1, 17, 0, 21, 0, 11));
                    s59Var.f(R.raw.raised_hand, lq7.u1, lq7.u1, null);
                    s59Var.setAutoRepeat(false);
                    s59Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(hl.o());
                    textView2.setGravity(17);
                    textView2.setText(xd6.M0(2131751379, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = xrb.G6;
                    vsb.X(textView2, i12, trbVar);
                    linearLayout.addView(textView2, rwe.t(-1, -2, 17, 20, 0, 20, 14));
                    jo8 jo8Var = new jo8(context, trbVar);
                    jo8Var.a.l(xd6.M0(2131751378, null), false);
                    jo8Var.b.setText(xd6.M0(2131751375, null));
                    jo8Var.d.setVisibility(8);
                    ImageView imageView = jo8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    vsb.s(imageView, i12, trbVar, mode);
                    linearLayout.addView(jo8Var, rwe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    jo8 jo8Var2 = new jo8(context, trbVar);
                    jo8Var2.a.l(xd6.M0(2131751377, null), false);
                    jo8Var2.b.setText(xd6.M0(2131751374, null));
                    jo8Var2.d.setVisibility(8);
                    ImageView imageView2 = jo8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    vsb.s(imageView2, i12, trbVar, mode);
                    linearLayout.addView(jo8Var2, rwe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    jo8 jo8Var3 = new jo8(context, trbVar);
                    jo8Var3.a.l(xd6.M0(2131751376, null), false);
                    jo8Var3.b.setText(xd6.M0(2131751373, null));
                    jo8Var3.d.setVisibility(8);
                    ImageView imageView3 = jo8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    vsb.s(imageView3, i12, trbVar, mode);
                    linearLayout.addView(jo8Var3, rwe.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    d51 d51Var = new d51(trbVar, context, true);
                    d51Var.setOnClickListener(new t(zArr, ax0Var, (byte) 16));
                    d51Var.f();
                    d51Var.i(xd6.M0(2131751380, null), false, true);
                    linearLayout.addView(d51Var, rwe.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.O = linearLayout;
                    h.show();
                    h.n(new ff2(zArr, hk8Var, (byte) 23));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().r5(profileActivity.e1, 0, false, new yo2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = xd6.J0(1, "DeleteTopics");
                id idVar2 = alertDialog$Builder2.a;
                idVar2.S = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic f = ef7.s1(i10).h4.f(profileActivity.f1, profileActivity.g1);
                final byte b3 = 0;
                idVar2.U = xd6.a0("DeleteSelectedTopic", null, 2131751455, f == null ? "topic" : f.title);
                alertDialog$Builder2.j(xd6.M0(2131751555, null), new fd(this) { // from class: pu8
                    public final /* synthetic */ ru8 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // fd
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void u(id idVar3, int i13) {
                        zm5 zm5Var;
                        zm5 zm5Var2;
                        zm5 zm5Var3;
                        zm5 zm5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        ne7 ne7Var;
                        TLRPC.Photo photo;
                        byte b4 = b3;
                        ru8 ru8Var = this.b;
                        switch (b4) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = ru8Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                profileActivity2.J1 = (byte) 0;
                                zm5Var = ((e) profileActivity2).parentLayout;
                                if (zm5Var != null) {
                                    zm5Var2 = ((e) profileActivity2).parentLayout;
                                    if (zm5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < zm5Var3.getFragmentStack().size(); i16++) {
                                            zm5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) zm5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof cv1) && ((cv1) eVar).c() == profileActivity2.g1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new e31(p11.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, xd6.J0(1, "TopicsDeleted")).j();
                                }
                                idVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = ru8Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (ef7.s1(i14).x2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.j1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = ru8Var.b;
                                int realPosition = profileActivity4.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.w2;
                                if (profileActivity4.J2 == null || realPosition != 0) {
                                    if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().l2(userFull, true);
                                        profileActivity4.d4(false);
                                    }
                                    if (profileActivity4.o0.getRealCount() == 1) {
                                        profileActivity4.s3(true);
                                    }
                                    if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize x = zc4.x(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize x2 = zc4.x(F2.sizes, 1000, false, null, false);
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
                                        uh7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.c(new ig7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                    }
                                    xt8 xt8Var = profileActivity4.o0;
                                    ArrayList arrayList2 = xt8Var.Y0;
                                    ArrayList arrayList3 = xt8Var.W0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (ne7Var = xt8Var.T0) == null) {
                                            arrayList3.remove(realPosition);
                                            xt8Var.V0.remove(realPosition);
                                            xt8Var.U0.remove(realPosition);
                                            xt8Var.X0.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            xt8Var.Z0.remove(realPosition);
                                            xt8Var.a1.remove(realPosition);
                                            xt8Var.b1.remove(realPosition);
                                            xt8Var.e1.delete(realPosition);
                                            xt8Var.c1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                xt8Var.Q0 = (mp5) arrayList2.get(0);
                                                xt8Var.R0 = null;
                                                xt8Var.S0 = null;
                                            }
                                            xt8Var.E0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            ne7Var.e(photo2.id);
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
                                            profileActivity4.a.z0(0, m.getTop() - profileActivity4.c2(), v43.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.r0.a();
                                    if (profileActivity4.p6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                    }
                                    profileActivity4.p2 = (hl.P1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || hl.B1()) ? false : true;
                                    profileActivity4.J2 = null;
                                    profileActivity4.K2 = null;
                                    xt8 xt8Var2 = profileActivity4.o0;
                                    xt8Var2.I0 = true;
                                    xt8Var2.L0 = profileActivity4.L2;
                                    xt8Var2.r1 = null;
                                    xt8Var2.s1 = null;
                                    xt8Var2.setCreateThumbFromParent(false);
                                    profileActivity4.d4(true);
                                    profileActivity4.B3(false, true);
                                    lq7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = ef7.s5;
                                    notificationCenter.k(2, Integer.valueOf(ef7.s5));
                                    profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(xd6.M0(2131752562, null), new vd8((byte) 6));
                idVar2.show();
                TextView textView3 = (TextView) idVar2.c(-1);
                if (textView3 != null) {
                    vsb.X(textView3, xrb.q7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                ef9.G0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.q1) {
                    profileActivity.presentFragment(u1c.e0(profileActivity.f1, profileActivity.g1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j3 = profileActivity.f1;
                if (j3 != 0) {
                    bundle3.putLong("chat_id", j3);
                } else if (profileActivity.s2) {
                    bundle3.putLong("user_id", profileActivity.e1);
                }
                n92 n92Var = new n92(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    n92Var.p0(chatFull);
                } else {
                    n92Var.q0(profileActivity.w2);
                }
                profileActivity.presentFragment(n92Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X13 != null) {
                    Bundle j4 = se4.j(2, "onlySelect", "dialogsType", true);
                    j4.putBoolean("resetDelegate", false);
                    j4.putBoolean("closeFragment", false);
                    gk3 gk3Var2 = new gk3(j4);
                    gk3Var2.E2 = new u78((Object) this, (Object) X13, (Object) gk3Var2, (byte) 3);
                    profileActivity.presentFragment(gk3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.V2();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.E2 != null) {
                        j = ig3.E(r0.id);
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
                    qu6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = qu6.U1;
                    mediaDataController.z0(j, 0, null);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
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
                        lg2 lg2Var = new lg2(bundle4);
                        lg2Var.A0(profileActivity.v2);
                        profileActivity.presentFragment(lg2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.Y2();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(q5b.d0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.b3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.S2();
                        return;
                    }
                    if (i == 48) {
                        kyc kycVar = new kyc(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)));
                        kycVar.g0 = true;
                        profileActivity.presentFragment(kycVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle j6 = uv6.j(2, TeXSymbolParser.TYPE_ATTR);
                        j6.putLong("dialog_id", -profileActivity.f1);
                        lo6 lo6Var = new lo6(j6, null);
                        lo6Var.c = profileActivity.v2;
                        profileActivity.presentFragment(lo6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M02 = xd6.M0(2131754063, null);
                        id idVar3 = alertDialog$Builder3.a;
                        idVar3.S = M02;
                        idVar3.U = xd6.M0(2131754064, null);
                        alertDialog$Builder3.j(xd6.M0(2131744564, null), new fd(this) { // from class: pu8
                            public final /* synthetic */ ru8 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // fd
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void u(id idVar32, int i13) {
                                zm5 zm5Var;
                                zm5 zm5Var2;
                                zm5 zm5Var3;
                                zm5 zm5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                ne7 ne7Var;
                                TLRPC.Photo photo;
                                byte b4 = b;
                                ru8 ru8Var = this.b;
                                switch (b4) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = ru8Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                        profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                        profileActivity2.J1 = (byte) 0;
                                        zm5Var = ((e) profileActivity2).parentLayout;
                                        if (zm5Var != null) {
                                            zm5Var2 = ((e) profileActivity2).parentLayout;
                                            if (zm5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < zm5Var3.getFragmentStack().size(); i16++) {
                                                    zm5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) zm5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof cv1) && ((cv1) eVar).c() == profileActivity2.g1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new e31(p11.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, xd6.J0(1, "TopicsDeleted")).j();
                                        }
                                        idVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = ru8Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (ef7.s1(i14).x2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.j1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = ru8Var.b;
                                        int realPosition = profileActivity4.o0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.w2;
                                        if (profileActivity4.J2 == null || realPosition != 0) {
                                            if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().l2(userFull, true);
                                                profileActivity4.d4(false);
                                            }
                                            if (profileActivity4.o0.getRealCount() == 1) {
                                                profileActivity4.s3(true);
                                            }
                                            if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize x = zc4.x(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize x2 = zc4.x(F2.sizes, 1000, false, null, false);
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
                                                uh7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.c(new ig7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                            }
                                            xt8 xt8Var = profileActivity4.o0;
                                            ArrayList arrayList2 = xt8Var.Y0;
                                            ArrayList arrayList3 = xt8Var.W0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (ne7Var = xt8Var.T0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    xt8Var.V0.remove(realPosition);
                                                    xt8Var.U0.remove(realPosition);
                                                    xt8Var.X0.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    xt8Var.Z0.remove(realPosition);
                                                    xt8Var.a1.remove(realPosition);
                                                    xt8Var.b1.remove(realPosition);
                                                    xt8Var.e1.delete(realPosition);
                                                    xt8Var.c1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        xt8Var.Q0 = (mp5) arrayList2.get(0);
                                                        xt8Var.R0 = null;
                                                        xt8Var.S0 = null;
                                                    }
                                                    xt8Var.E0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    ne7Var.e(photo2.id);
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
                                                    profileActivity4.a.z0(0, m.getTop() - profileActivity4.c2(), v43.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.r0.a();
                                            if (profileActivity4.p6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                            }
                                            profileActivity4.p2 = (hl.P1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || hl.B1()) ? false : true;
                                            profileActivity4.J2 = null;
                                            profileActivity4.K2 = null;
                                            xt8 xt8Var2 = profileActivity4.o0;
                                            xt8Var2.I0 = true;
                                            xt8Var2.L0 = profileActivity4.L2;
                                            xt8Var2.r1 = null;
                                            xt8Var2.s1 = null;
                                            xt8Var2.setCreateThumbFromParent(false);
                                            profileActivity4.d4(true);
                                            profileActivity4.B3(false, true);
                                            lq7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = ef7.s5;
                                            notificationCenter.k(2, Integer.valueOf(ef7.s5));
                                            profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(xd6.M0(2131752562, null), null);
                        profileActivity.showDialog(idVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        wt0.l(i9, profileActivity.e1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || g11.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            xt8 xt8Var = profileActivity.o0;
                            mp5 D = xt8Var.D(xt8Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                zc4.H(i8);
                                File K = zc4.K(D.f, z ? "mp4" : null, true, true);
                                if (z && !K.exists()) {
                                    K = new File(zc4.A(0), zc4.s("mp4", D.f));
                                }
                                if (K.exists()) {
                                    MediaController.g0(K.toString(), profileActivity.getParentActivity(), 0, null, null, new sa((byte) 5, this, z));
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
                        n78 n78Var = new n78();
                        n78Var.I = profileActivity;
                        profileActivity.presentFragment(n78Var);
                        return;
                    }
                    if (i == 42) {
                        if (hl.g(profileActivity.getMessagesController().N2 + "/" + jfc.p(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))))) {
                            e31.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new xe1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new dk6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (ef7.s1(i3).x2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.o0.getRealPosition();
                            mp5 D2 = profileActivity.o0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                zc4.H(i4);
                                Drawable[] drawableArr = PhotoViewer.e9;
                                File K2 = zc4.K(D2.f, PhotoViewer.o0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    mp5 G = profileActivity.o0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    zc4.H(i5);
                                    str = zc4.K(G == null ? null : G.f, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.r0.p(K2.getAbsolutePath(), str, r9);
                                return;
                            }
                            return;
                        }
                        if (i != 35) {
                            if (i == 36) {
                                profileActivity.X2();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        xt8 xt8Var2 = profileActivity.o0;
                        mp5 D3 = xt8Var2.D(xt8Var2.getRealPosition());
                        if (D3 != null) {
                            byte b4 = D3.p;
                            id idVar4 = alertDialog$Builder4.a;
                            if (b4 == 2) {
                                r6 = 0;
                                idVar4.S = xd6.M0(2131754068, null);
                                idVar4.U = xd6.M0(2131754070, null);
                            } else {
                                r6 = 0;
                                idVar4.S = xd6.M0(2131754079, null);
                                idVar4.U = xd6.M0(2131754081, null);
                            }
                            final byte b5 = 2;
                            alertDialog$Builder4.j(xd6.M0(2131751555, r6), new fd(this) { // from class: pu8
                                public final /* synthetic */ ru8 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // fd
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void u(id idVar32, int i13) {
                                    zm5 zm5Var;
                                    zm5 zm5Var2;
                                    zm5 zm5Var3;
                                    zm5 zm5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    ne7 ne7Var;
                                    TLRPC.Photo photo;
                                    byte b42 = b5;
                                    ru8 ru8Var = this.b;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = ru8Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                            profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                            profileActivity2.J1 = (byte) 0;
                                            zm5Var = ((e) profileActivity2).parentLayout;
                                            if (zm5Var != null) {
                                                zm5Var2 = ((e) profileActivity2).parentLayout;
                                                if (zm5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < zm5Var3.getFragmentStack().size(); i16++) {
                                                        zm5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) zm5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof cv1) && ((cv1) eVar).c() == profileActivity2.g1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new e31(p11.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, xd6.J0(1, "TopicsDeleted")).j();
                                            }
                                            idVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = ru8Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (ef7.s1(i14).x2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.j1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = ru8Var.b;
                                            int realPosition2 = profileActivity4.o0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.o0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.w2;
                                            if (profileActivity4.J2 == null || realPosition2 != 0) {
                                                if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().l2(userFull, true);
                                                    profileActivity4.d4(false);
                                                }
                                                if (profileActivity4.o0.getRealCount() == 1) {
                                                    profileActivity4.s3(true);
                                                }
                                                if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize x = zc4.x(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize x2 = zc4.x(F2.sizes, 1000, false, null, false);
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
                                                    uh7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.c(new ig7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                                }
                                                xt8 xt8Var3 = profileActivity4.o0;
                                                ArrayList arrayList2 = xt8Var3.Y0;
                                                ArrayList arrayList3 = xt8Var3.W0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (ne7Var = xt8Var3.T0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        xt8Var3.V0.remove(realPosition2);
                                                        xt8Var3.U0.remove(realPosition2);
                                                        xt8Var3.X0.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        xt8Var3.Z0.remove(realPosition2);
                                                        xt8Var3.a1.remove(realPosition2);
                                                        xt8Var3.b1.remove(realPosition2);
                                                        xt8Var3.e1.delete(realPosition2);
                                                        xt8Var3.c1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            xt8Var3.Q0 = (mp5) arrayList2.get(0);
                                                            xt8Var3.R0 = null;
                                                            xt8Var3.S0 = null;
                                                        }
                                                        xt8Var3.E0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        ne7Var.e(photo2.id);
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
                                                        profileActivity4.a.z0(0, m.getTop() - profileActivity4.c2(), v43.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.r0.a();
                                                if (profileActivity4.p6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                                }
                                                profileActivity4.p2 = (hl.P1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || hl.B1()) ? false : true;
                                                profileActivity4.J2 = null;
                                                profileActivity4.K2 = null;
                                                xt8 xt8Var22 = profileActivity4.o0;
                                                xt8Var22.I0 = true;
                                                xt8Var22.L0 = profileActivity4.L2;
                                                xt8Var22.r1 = null;
                                                xt8Var22.s1 = null;
                                                xt8Var22.setCreateThumbFromParent(false);
                                                profileActivity4.d4(true);
                                                profileActivity4.B3(false, true);
                                                lq7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = ef7.s5;
                                                notificationCenter.k(2, Integer.valueOf(ef7.s5));
                                                profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(xd6.M0(2131752562, r6), r6);
                            profileActivity.showDialog(idVar4);
                            TextView textView4 = (TextView) idVar4.c(-1);
                            if (textView4 != null) {
                                vsb.X(textView4, xrb.q7, profileActivity.A0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.o0.getRealPosition();
                    TLRPC.Photo F = profileActivity.o0.F(realPosition2);
                    if (F != null) {
                        xt8 xt8Var3 = profileActivity.o0;
                        ArrayList arrayList = xt8Var3.c1;
                        ArrayList arrayList2 = xt8Var3.b1;
                        ArrayList arrayList3 = xt8Var3.a1;
                        ArrayList arrayList4 = xt8Var3.Z0;
                        ArrayList arrayList5 = xt8Var3.X0;
                        ArrayList arrayList6 = xt8Var3.V0;
                        ArrayList arrayList7 = xt8Var3.Y0;
                        ArrayList arrayList8 = xt8Var3.W0;
                        ne7 ne7Var = xt8Var3.T0;
                        if (ne7Var != null) {
                            ne7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            xt8Var3.d1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = xt8Var3.U0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            mp5 mp5Var = (mp5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, mp5Var);
                            mp5 mp5Var2 = (mp5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, mp5Var2);
                            mp5 mp5Var3 = (mp5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, mp5Var3);
                            hhc hhcVar = (hhc) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, hhcVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f2 = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f2);
                            xt8Var3.Q0 = (mp5) arrayList7.get(0);
                        }
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        wec userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new yq8(this, userConfig, F, (byte) 5));
                        profileActivity.M.m(profileActivity.e1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize x = zc4.x(F.sizes, 800, false, null, false);
                        if (X14 != null) {
                            TLRPC.PhotoSize x2 = zc4.x(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = X14.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = x2.location;
                            userProfilePhoto.photo_big = x.location;
                            userConfig.v(X14);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            lq7.f(i7).k(lq7.j0, new Object[0]);
                            profileActivity.d4(true);
                        }
                        xt8 xt8Var4 = profileActivity.o0;
                        xt8Var4.E0.g();
                        xt8Var4.L();
                        return;
                    }
                    return;
                }
            } else {
                i2 = 16;
            }
            profileActivity.R2(i == i2);
        }
    }
}
