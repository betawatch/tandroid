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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rt8 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public rt8(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [fe, java.lang.String] */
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
        wja wjaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                vt8 vt8Var = profileActivity.O;
                if (vt8Var == null || (wjaVar = vt8Var.L0) == null || !wjaVar.o0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.I3();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.T2(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                TLRPC.User Y1 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", Y1.id);
                bundle.putBoolean("addContact", true);
                hv2 hv2Var = new hv2(bundle, profileActivity.A0);
                hv2Var.P = new ls8(profileActivity, Y1);
                profileActivity.presentFragment(hv2Var);
                return;
            }
            if (i == 3) {
                Bundle j2 = te4.j(3, "onlySelect", "dialogsType", true);
                j2.putString("selectAlertString", nd6.M0(2131745326, null));
                j2.putString("selectAlertStringGroup", nd6.M0(2131745327, null));
                bl3 bl3Var = new bl3(j2);
                bl3Var.E2 = profileActivity;
                profileActivity.presentFragment(bl3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new hv2(bundle2, profileActivity.A0));
                return;
            }
            if (i == 5) {
                TLRPC.User Y12 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                if (Y12 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                String M0 = nd6.M0(2131751485, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131754064, null);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new va8((Object) this, (Object) Y12, (byte) 13));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                profileActivity.showDialog(ieVar);
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, profileActivity.A0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.N2(false);
                return;
            }
            if (i == 45) {
                profileActivity.N2(true);
                return;
            }
            byte b2 = 10;
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new jn8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                wqb wqbVar = profileActivity.A0;
                aj8 aj8Var = new aj8(this, b2);
                Pattern pattern = jk.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    my0 h = mk9.h(1, null, context, false);
                    zx0 zx0Var = h.y0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    t49 t49Var = new t49(context);
                    linearLayout.addView(t49Var, dve.t(op7.u1, op7.u1, 17, 0, 21, 0, 11));
                    t49Var.f(R.raw.raised_hand, op7.u1, op7.u1, null);
                    t49Var.setAutoRepeat(false);
                    t49Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(hm.o());
                    textView2.setGravity(17);
                    textView2.setText(nd6.M0(2131751355, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = brb.G6;
                    asb.X(textView2, i12, wqbVar);
                    linearLayout.addView(textView2, dve.t(-1, -2, 17, 20, 0, 20, 14));
                    kn8 kn8Var = new kn8(context, wqbVar);
                    kn8Var.a.l(nd6.M0(2131751354, null), false);
                    kn8Var.b.setText(nd6.M0(2131751351, null));
                    kn8Var.d.setVisibility(8);
                    ImageView imageView = kn8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    asb.s(imageView, i12, wqbVar, mode);
                    linearLayout.addView(kn8Var, dve.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    kn8 kn8Var2 = new kn8(context, wqbVar);
                    kn8Var2.a.l(nd6.M0(2131751353, null), false);
                    kn8Var2.b.setText(nd6.M0(2131751350, null));
                    kn8Var2.d.setVisibility(8);
                    ImageView imageView2 = kn8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    asb.s(imageView2, i12, wqbVar, mode);
                    linearLayout.addView(kn8Var2, dve.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    kn8 kn8Var3 = new kn8(context, wqbVar);
                    kn8Var3.a.l(nd6.M0(2131751352, null), false);
                    kn8Var3.b.setText(nd6.M0(2131751349, null));
                    kn8Var3.d.setVisibility(8);
                    ImageView imageView3 = kn8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    asb.s(imageView3, i12, wqbVar, mode);
                    linearLayout.addView(kn8Var3, dve.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    c61 c61Var = new c61(wqbVar, context, true);
                    c61Var.setOnClickListener(new t(zArr, zx0Var, (byte) 16));
                    c61Var.f();
                    c61Var.i(nd6.M0(2131751356, null), false, true);
                    linearLayout.addView(c61Var, dve.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.O = linearLayout;
                    h.show();
                    h.n(new bg2(zArr, aj8Var, (byte) 24));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().s5(profileActivity.e1, 0, false, new up2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = nd6.J0(1, "DeleteTopics");
                ie ieVar2 = alertDialog$Builder2.a;
                ieVar2.S = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic f = ye7.t1(i10).h4.f(profileActivity.f1, profileActivity.g1);
                final byte b3 = 0;
                ieVar2.U = nd6.a0("DeleteSelectedTopic", null, 2131751431, f == null ? "topic" : f.title);
                alertDialog$Builder2.j(nd6.M0(2131751531, null), new fe(this) { // from class: pt8
                    public final /* synthetic */ rt8 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // fe
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void v(ie ieVar3, int i13) {
                        qm5 qm5Var;
                        qm5 qm5Var2;
                        qm5 qm5Var3;
                        qm5 qm5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        he7 he7Var;
                        TLRPC.Photo photo;
                        byte b4 = b3;
                        rt8 rt8Var = this.b;
                        switch (b4) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = rt8Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                profileActivity2.J1 = (byte) 0;
                                qm5Var = ((e) profileActivity2).parentLayout;
                                if (qm5Var != null) {
                                    qm5Var2 = ((e) profileActivity2).parentLayout;
                                    if (qm5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < qm5Var3.getFragmentStack().size(); i16++) {
                                            qm5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) qm5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof zv1) && ((zv1) eVar).c() == profileActivity2.g1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new d41(o21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, nd6.J0(1, "TopicsDeleted")).j();
                                }
                                ieVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = rt8Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (ye7.t1(i14).y2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.j1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().Y1(Long.valueOf(profileActivity3.e1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = rt8Var.b;
                                int realPosition = profileActivity4.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.w2;
                                if (profileActivity4.J2 == null || realPosition != 0) {
                                    if (profileActivity4.A5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().l2(userFull, true);
                                        profileActivity4.h4(false);
                                    }
                                    if (profileActivity4.o0.getRealCount() == 1) {
                                        profileActivity4.w3(true);
                                    }
                                    if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize w = ad4.w(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize w2 = ad4.w(F2.sizes, 1000, false, null, false);
                                            if (w != null && w2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = w.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = w2.location;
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
                                        nh7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.c(new cg7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                    }
                                    ys8 ys8Var = profileActivity4.o0;
                                    ArrayList arrayList2 = ys8Var.Y0;
                                    ArrayList arrayList3 = ys8Var.W0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (he7Var = ys8Var.T0) == null) {
                                            arrayList3.remove(realPosition);
                                            ys8Var.V0.remove(realPosition);
                                            ys8Var.U0.remove(realPosition);
                                            ys8Var.X0.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            ys8Var.Z0.remove(realPosition);
                                            ys8Var.a1.remove(realPosition);
                                            ys8Var.b1.remove(realPosition);
                                            ys8Var.e1.delete(realPosition);
                                            ys8Var.c1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                ys8Var.Q0 = (ep5) arrayList2.get(0);
                                                ys8Var.R0 = null;
                                                ys8Var.S0 = null;
                                            }
                                            ys8Var.E0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            he7Var.e(photo2.id);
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
                                            profileActivity4.a.y0(0, m.getTop() - profileActivity4.e2(), r53.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.r0.a();
                                    if (profileActivity4.u6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.u6, true);
                                    }
                                    profileActivity4.p2 = (hm.O1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || hm.A1()) ? false : true;
                                    profileActivity4.J2 = null;
                                    profileActivity4.K2 = null;
                                    ys8 ys8Var2 = profileActivity4.o0;
                                    ys8Var2.I0 = true;
                                    ys8Var2.L0 = profileActivity4.L2;
                                    ys8Var2.r1 = null;
                                    ys8Var2.s1 = null;
                                    ys8Var2.setCreateThumbFromParent(false);
                                    profileActivity4.h4(true);
                                    profileActivity4.F3(false, true);
                                    op7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = ye7.t5;
                                    notificationCenter.k(2, Integer.valueOf(ye7.t5));
                                    profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(nd6.M0(2131752538, null), new vr8((byte) 1));
                ieVar2.show();
                TextView textView3 = (TextView) ieVar2.c(-1);
                if (textView3 != null) {
                    asb.X(textView3, brb.q7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                he9.G0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.q1) {
                    profileActivity.presentFragment(y0c.f0(profileActivity.f1, profileActivity.g1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j3 = profileActivity.f1;
                if (j3 != 0) {
                    bundle3.putLong("chat_id", j3);
                } else if (profileActivity.s2) {
                    bundle3.putLong("user_id", profileActivity.e1);
                }
                ja2 ja2Var = new ja2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    ja2Var.q0(chatFull);
                } else {
                    ja2Var.r0(profileActivity.w2);
                }
                profileActivity.presentFragment(ja2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User Y13 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                if (Y13 != null) {
                    Bundle j4 = te4.j(2, "onlySelect", "dialogsType", true);
                    j4.putBoolean("resetDelegate", false);
                    j4.putBoolean("closeFragment", false);
                    bl3 bl3Var2 = new bl3(j4);
                    bl3Var2.E2 = new w68((Object) this, (Object) Y13, (Object) bl3Var2, (byte) 3);
                    profileActivity.presentFragment(bl3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.Y2();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.E2 != null) {
                        j = fh3.E(r0.id);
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
                    iu6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = iu6.U1;
                    mediaDataController.z0(j, 0, null);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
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
                        hh2 hh2Var = new hh2(bundle4);
                        hh2Var.B0(profileActivity.v2);
                        profileActivity.presentFragment(hh2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.b3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(q4b.e0(profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.f1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.f3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.V2();
                        return;
                    }
                    if (i == 48) {
                        jxc jxcVar = new jxc(profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1)));
                        jxcVar.g0 = true;
                        profileActivity.presentFragment(jxcVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle j6 = ow6.j(2, TeXSymbolParser.TYPE_ATTR);
                        j6.putLong("dialog_id", -profileActivity.f1);
                        co6 co6Var = new co6(j6, null);
                        co6Var.c = profileActivity.v2;
                        profileActivity.presentFragment(co6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M02 = nd6.M0(2131754039, null);
                        ie ieVar3 = alertDialog$Builder3.a;
                        ieVar3.S = M02;
                        ieVar3.U = nd6.M0(2131754040, null);
                        alertDialog$Builder3.j(nd6.M0(2131744540, null), new fe(this) { // from class: pt8
                            public final /* synthetic */ rt8 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // fe
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void v(ie ieVar32, int i13) {
                                qm5 qm5Var;
                                qm5 qm5Var2;
                                qm5 qm5Var3;
                                qm5 qm5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                he7 he7Var;
                                TLRPC.Photo photo;
                                byte b4 = b;
                                rt8 rt8Var = this.b;
                                switch (b4) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = rt8Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                        profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                        profileActivity2.J1 = (byte) 0;
                                        qm5Var = ((e) profileActivity2).parentLayout;
                                        if (qm5Var != null) {
                                            qm5Var2 = ((e) profileActivity2).parentLayout;
                                            if (qm5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < qm5Var3.getFragmentStack().size(); i16++) {
                                                    qm5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) qm5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof zv1) && ((zv1) eVar).c() == profileActivity2.g1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new d41(o21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, nd6.J0(1, "TopicsDeleted")).j();
                                        }
                                        ieVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = rt8Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (ye7.t1(i14).y2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.j1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().Y1(Long.valueOf(profileActivity3.e1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = rt8Var.b;
                                        int realPosition = profileActivity4.o0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.w2;
                                        if (profileActivity4.J2 == null || realPosition != 0) {
                                            if (profileActivity4.A5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().l2(userFull, true);
                                                profileActivity4.h4(false);
                                            }
                                            if (profileActivity4.o0.getRealCount() == 1) {
                                                profileActivity4.w3(true);
                                            }
                                            if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize w = ad4.w(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize w2 = ad4.w(F2.sizes, 1000, false, null, false);
                                                    if (w != null && w2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = w.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = w2.location;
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
                                                nh7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.c(new cg7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                            }
                                            ys8 ys8Var = profileActivity4.o0;
                                            ArrayList arrayList2 = ys8Var.Y0;
                                            ArrayList arrayList3 = ys8Var.W0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (he7Var = ys8Var.T0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    ys8Var.V0.remove(realPosition);
                                                    ys8Var.U0.remove(realPosition);
                                                    ys8Var.X0.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    ys8Var.Z0.remove(realPosition);
                                                    ys8Var.a1.remove(realPosition);
                                                    ys8Var.b1.remove(realPosition);
                                                    ys8Var.e1.delete(realPosition);
                                                    ys8Var.c1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        ys8Var.Q0 = (ep5) arrayList2.get(0);
                                                        ys8Var.R0 = null;
                                                        ys8Var.S0 = null;
                                                    }
                                                    ys8Var.E0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    he7Var.e(photo2.id);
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
                                                    profileActivity4.a.y0(0, m.getTop() - profileActivity4.e2(), r53.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.r0.a();
                                            if (profileActivity4.u6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.u6, true);
                                            }
                                            profileActivity4.p2 = (hm.O1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || hm.A1()) ? false : true;
                                            profileActivity4.J2 = null;
                                            profileActivity4.K2 = null;
                                            ys8 ys8Var2 = profileActivity4.o0;
                                            ys8Var2.I0 = true;
                                            ys8Var2.L0 = profileActivity4.L2;
                                            ys8Var2.r1 = null;
                                            ys8Var2.s1 = null;
                                            ys8Var2.setCreateThumbFromParent(false);
                                            profileActivity4.h4(true);
                                            profileActivity4.F3(false, true);
                                            op7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = ye7.t5;
                                            notificationCenter.k(2, Integer.valueOf(ye7.t5));
                                            profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(nd6.M0(2131752538, null), null);
                        profileActivity.showDialog(ieVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        wu0.l(i9, profileActivity.e1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || f21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            ys8 ys8Var = profileActivity.o0;
                            ep5 D = ys8Var.D(ys8Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                ad4.G(i8);
                                File J = ad4.J(D.f, z ? "mp4" : null, true, true);
                                if (z && !J.exists()) {
                                    J = new File(ad4.z(0), ad4.r("mp4", D.f));
                                }
                                if (J.exists()) {
                                    MediaController.g0(J.toString(), profileActivity.getParentActivity(), 0, null, null, new sa((byte) 5, this, z));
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
                        p68 p68Var = new p68();
                        p68Var.I = profileActivity;
                        profileActivity.presentFragment(p68Var);
                        return;
                    }
                    if (i == 42) {
                        if (hm.g(profileActivity.getMessagesController().N2 + "/" + nec.p(profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1))))) {
                            d41.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new vf1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new uj6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (ye7.t1(i3).y2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.o0.getRealPosition();
                            ep5 D2 = profileActivity.o0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                ad4.G(i4);
                                Drawable[] drawableArr = PhotoViewer.e9;
                                File J2 = ad4.J(D2.f, PhotoViewer.o0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    ep5 G = profileActivity.o0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    ad4.G(i5);
                                    str = ad4.J(G == null ? null : G.f, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.r0.p(J2.getAbsolutePath(), str, r9);
                                return;
                            }
                            return;
                        }
                        if (i != 35) {
                            if (i == 36) {
                                profileActivity.a3();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        ys8 ys8Var2 = profileActivity.o0;
                        ep5 D3 = ys8Var2.D(ys8Var2.getRealPosition());
                        if (D3 != null) {
                            byte b4 = D3.p;
                            ie ieVar4 = alertDialog$Builder4.a;
                            if (b4 == 2) {
                                r6 = 0;
                                ieVar4.S = nd6.M0(2131754044, null);
                                ieVar4.U = nd6.M0(2131754046, null);
                            } else {
                                r6 = 0;
                                ieVar4.S = nd6.M0(2131754055, null);
                                ieVar4.U = nd6.M0(2131754057, null);
                            }
                            final byte b5 = 2;
                            alertDialog$Builder4.j(nd6.M0(2131751531, r6), new fe(this) { // from class: pt8
                                public final /* synthetic */ rt8 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // fe
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void v(ie ieVar32, int i13) {
                                    qm5 qm5Var;
                                    qm5 qm5Var2;
                                    qm5 qm5Var3;
                                    qm5 qm5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    he7 he7Var;
                                    TLRPC.Photo photo;
                                    byte b42 = b5;
                                    rt8 rt8Var = this.b;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = rt8Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                            profileActivity2.getMessagesController().h4.d(arrayList, profileActivity2.f1);
                                            profileActivity2.J1 = (byte) 0;
                                            qm5Var = ((e) profileActivity2).parentLayout;
                                            if (qm5Var != null) {
                                                qm5Var2 = ((e) profileActivity2).parentLayout;
                                                if (qm5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < qm5Var3.getFragmentStack().size(); i16++) {
                                                        qm5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) qm5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof zv1) && ((zv1) eVar).c() == profileActivity2.g1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new d41(o21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, nd6.J0(1, "TopicsDeleted")).j();
                                            }
                                            ieVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = rt8Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (ye7.t1(i14).y2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.j1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().Y1(Long.valueOf(profileActivity3.e1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = rt8Var.b;
                                            int realPosition2 = profileActivity4.o0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.o0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.w2;
                                            if (profileActivity4.J2 == null || realPosition2 != 0) {
                                                if (profileActivity4.A5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().l2(userFull, true);
                                                    profileActivity4.h4(false);
                                                }
                                                if (profileActivity4.o0.getRealCount() == 1) {
                                                    profileActivity4.w3(true);
                                                }
                                                if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize w = ad4.w(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize w2 = ad4.w(F2.sizes, 1000, false, null, false);
                                                        if (w != null && w2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = w.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = w2.location;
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
                                                    nh7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.c(new cg7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                                }
                                                ys8 ys8Var3 = profileActivity4.o0;
                                                ArrayList arrayList2 = ys8Var3.Y0;
                                                ArrayList arrayList3 = ys8Var3.W0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (he7Var = ys8Var3.T0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        ys8Var3.V0.remove(realPosition2);
                                                        ys8Var3.U0.remove(realPosition2);
                                                        ys8Var3.X0.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        ys8Var3.Z0.remove(realPosition2);
                                                        ys8Var3.a1.remove(realPosition2);
                                                        ys8Var3.b1.remove(realPosition2);
                                                        ys8Var3.e1.delete(realPosition2);
                                                        ys8Var3.c1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            ys8Var3.Q0 = (ep5) arrayList2.get(0);
                                                            ys8Var3.R0 = null;
                                                            ys8Var3.S0 = null;
                                                        }
                                                        ys8Var3.E0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        he7Var.e(photo2.id);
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
                                                        profileActivity4.a.y0(0, m.getTop() - profileActivity4.e2(), r53.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.r0.a();
                                                if (profileActivity4.u6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.u6, true);
                                                }
                                                profileActivity4.p2 = (hm.O1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || hm.A1()) ? false : true;
                                                profileActivity4.J2 = null;
                                                profileActivity4.K2 = null;
                                                ys8 ys8Var22 = profileActivity4.o0;
                                                ys8Var22.I0 = true;
                                                ys8Var22.L0 = profileActivity4.L2;
                                                ys8Var22.r1 = null;
                                                ys8Var22.s1 = null;
                                                ys8Var22.setCreateThumbFromParent(false);
                                                profileActivity4.h4(true);
                                                profileActivity4.F3(false, true);
                                                op7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = ye7.t5;
                                                notificationCenter.k(2, Integer.valueOf(ye7.t5));
                                                profileActivity4.getNotificationCenter().k(47, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(nd6.M0(2131752538, r6), r6);
                            profileActivity.showDialog(ieVar4);
                            TextView textView4 = (TextView) ieVar4.c(-1);
                            if (textView4 != null) {
                                asb.X(textView4, brb.q7, profileActivity.A0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.o0.getRealPosition();
                    TLRPC.Photo F = profileActivity.o0.F(realPosition2);
                    if (F != null) {
                        ys8 ys8Var3 = profileActivity.o0;
                        ArrayList arrayList = ys8Var3.c1;
                        ArrayList arrayList2 = ys8Var3.b1;
                        ArrayList arrayList3 = ys8Var3.a1;
                        ArrayList arrayList4 = ys8Var3.Z0;
                        ArrayList arrayList5 = ys8Var3.X0;
                        ArrayList arrayList6 = ys8Var3.V0;
                        ArrayList arrayList7 = ys8Var3.Y0;
                        ArrayList arrayList8 = ys8Var3.W0;
                        he7 he7Var = ys8Var3.T0;
                        if (he7Var != null) {
                            he7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            ys8Var3.d1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = ys8Var3.U0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            ep5 ep5Var = (ep5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, ep5Var);
                            ep5 ep5Var2 = (ep5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, ep5Var2);
                            ep5 ep5Var3 = (ep5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, ep5Var3);
                            kgc kgcVar = (kgc) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, kgcVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f2 = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f2);
                            ys8Var3.Q0 = (ep5) arrayList7.get(0);
                        }
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        aec userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new dq8((Object) this, (Object) userConfig, (Object) F, (byte) 4));
                        profileActivity.M.m(profileActivity.e1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User Y14 = profileActivity.getMessagesController().Y1(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize w = ad4.w(F.sizes, 800, false, null, false);
                        if (Y14 != null) {
                            TLRPC.PhotoSize w2 = ad4.w(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = Y14.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = w2.location;
                            userProfilePhoto.photo_big = w.location;
                            userConfig.v(Y14);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            op7.f(i7).k(op7.j0, new Object[0]);
                            profileActivity.h4(true);
                        }
                        ys8 ys8Var4 = profileActivity.o0;
                        ys8Var4.E0.g();
                        ys8Var4.L();
                        return;
                    }
                    return;
                }
            } else {
                i2 = 16;
            }
            profileActivity.U2(i == i2);
        }
    }
}
