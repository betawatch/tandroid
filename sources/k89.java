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
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k89 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public k89(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, we] */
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
        yza yzaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                f79 f79Var = profileActivity.R;
                if (f79Var == null || (yzaVar = f79Var.z0) == null || !yzaVar.s0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.c4();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.n3(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                TLRPC.User a2 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", a2.id);
                bundle.putBoolean("addContact", true);
                bz2 bz2Var = new bz2(bundle, profileActivity.D0);
                bz2Var.S = new a79(profileActivity, a2);
                profileActivity.presentFragment(bz2Var);
                return;
            }
            if (i == 3) {
                Bundle k = rl4.k(3, "onlySelect", "dialogsType", true);
                k.putString("selectAlertString", xo6.M0(2131745183, null));
                k.putString("selectAlertStringGroup", xo6.M0(2131745184, null));
                gq3 gq3Var = new gq3(k);
                gq3Var.H2 = profileActivity;
                profileActivity.presentFragment(gq3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new bz2(bundle2, profileActivity.D0));
                return;
            }
            byte b2 = 17;
            if (i == 5) {
                TLRPC.User a22 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                if (a22 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                String M0 = xo6.M0(2131751475, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131754056, null);
                alertDialog$Builder.j(xo6.M0(2131751521, null), new ol8(this, a22, b2));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                profileActivity.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, profileActivity.D0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.h3(false);
                return;
            }
            if (i == 45) {
                profileActivity.h3(true);
                return;
            }
            byte b3 = 8;
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new z19(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                h8c h8cVar = profileActivity.D0;
                aq8 aq8Var = new aq8(this, (byte) 29);
                Pattern pattern = el.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    i01 h = dg9.h(1, null, context, false);
                    vz0 vz0Var = h.z0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    yj9 yj9Var = new yj9(context);
                    linearLayout.addView(yj9Var, mgf.t(j38.u1, j38.u1, 17, 0, 21, 0, 11));
                    yj9Var.f(R.raw.raised_hand, j38.u1, j38.u1, null);
                    yj9Var.setAutoRepeat(false);
                    yj9Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(cn.o());
                    textView2.setGravity(17);
                    textView2.setText(xo6.M0(2131751345, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = l8c.A6;
                    n9c.X(textView2, i12, h8cVar);
                    linearLayout.addView(textView2, mgf.t(-1, -2, 17, 20, 0, 20, 14));
                    a29 a29Var = new a29(context, h8cVar);
                    a29Var.a.l(xo6.M0(2131751344, null), false);
                    a29Var.b.setText(xo6.M0(2131751341, null));
                    a29Var.d.setVisibility(8);
                    ImageView imageView = a29Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    n9c.s(imageView, i12, h8cVar, mode);
                    linearLayout.addView(a29Var, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    a29 a29Var2 = new a29(context, h8cVar);
                    a29Var2.a.l(xo6.M0(2131751343, null), false);
                    a29Var2.b.setText(xo6.M0(2131751340, null));
                    a29Var2.d.setVisibility(8);
                    ImageView imageView2 = a29Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    n9c.s(imageView2, i12, h8cVar, mode);
                    linearLayout.addView(a29Var2, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    a29 a29Var3 = new a29(context, h8cVar);
                    a29Var3.a.l(xo6.M0(2131751342, null), false);
                    a29Var3.b.setText(xo6.M0(2131751339, null));
                    a29Var3.d.setVisibility(8);
                    ImageView imageView3 = a29Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    n9c.s(imageView3, i12, h8cVar, mode);
                    linearLayout.addView(a29Var3, mgf.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    f81 f81Var = new f81(h8cVar, context, true);
                    f81Var.setOnClickListener(new s(zArr, vz0Var, (byte) 16));
                    f81Var.f();
                    f81Var.i(xo6.M0(2131751346, null), false, true);
                    linearLayout.addView(f81Var, mgf.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.Q = linearLayout;
                    h.show();
                    h.m(new jj2(zArr, aq8Var, (byte) 25));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().w5(profileActivity.h1, 0, false, new it2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = xo6.J0(1, "DeleteTopics");
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic g = pq7.v1(i10).m4.g(profileActivity.i1, profileActivity.j1);
                final byte b4 = 0;
                efVar2.X = xo6.a0("DeleteSelectedTopic", null, 2131751421, g == null ? "topic" : g.title);
                alertDialog$Builder2.j(xo6.M0(2131751521, null), new we(this) { // from class: i89
                    public final /* synthetic */ k89 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // we
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void y(ef efVar3, int i13) {
                        hx5 hx5Var;
                        hx5 hx5Var2;
                        hx5 hx5Var3;
                        hx5 hx5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        yp7 yp7Var;
                        TLRPC.Photo photo;
                        byte b5 = b4;
                        k89 k89Var = this.b;
                        switch (b5) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = k89Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                profileActivity2.M1 = (byte) 0;
                                hx5Var = ((e) profileActivity2).parentLayout;
                                if (hx5Var != null) {
                                    hx5Var2 = ((e) profileActivity2).parentLayout;
                                    if (hx5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < hx5Var3.getFragmentStack().size(); i16++) {
                                            hx5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) hx5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof yx1) && ((yx1) eVar).c() == profileActivity2.j1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new d61(p41.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, xo6.J0(1, "TopicsDeleted")).j();
                                }
                                efVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = k89Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (pq7.v1(i14).A2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.m1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().a2(Long.valueOf(profileActivity3.h1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = k89Var.b;
                                int realPosition = profileActivity4.r0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.z2;
                                if (profileActivity4.M2 == null || realPosition != 0) {
                                    if (profileActivity4.E5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().p2(userFull, true);
                                        profileActivity4.B4(false);
                                    }
                                    if (profileActivity4.r0.getRealCount() == 1) {
                                        profileActivity4.Q3(true);
                                    }
                                    if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize y = ok4.y(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize y2 = ok4.y(F2.sizes, 1000, false, null, false);
                                            if (y != null && y2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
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
                                        et7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new jr7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                    }
                                    r79 r79Var = profileActivity4.r0;
                                    ArrayList arrayList2 = r79Var.b1;
                                    ArrayList arrayList3 = r79Var.Z0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (yp7Var = r79Var.W0) == null) {
                                            arrayList3.remove(realPosition);
                                            r79Var.Y0.remove(realPosition);
                                            r79Var.X0.remove(realPosition);
                                            r79Var.a1.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            r79Var.c1.remove(realPosition);
                                            r79Var.d1.remove(realPosition);
                                            r79Var.e1.remove(realPosition);
                                            r79Var.h1.delete(realPosition);
                                            r79Var.f1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                r79Var.T0 = (xz5) arrayList2.get(0);
                                                r79Var.U0 = null;
                                                r79Var.V0 = null;
                                            }
                                            r79Var.H0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            yp7Var.e(photo2.id);
                                            z = true;
                                        }
                                    }
                                    if (z || profileActivity4.r0.getRealCount() <= 0) {
                                        profileActivity4.r0.setVisibility(8);
                                        profileActivity4.i0.setForegroundAlpha(1.0f);
                                        profileActivity4.b0.setVisibility(0);
                                        profileActivity4.L0 = true;
                                        View m = profileActivity4.c.m(0);
                                        if (m != null) {
                                            profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), m93.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.u0.a();
                                    if (profileActivity4.D6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                    }
                                    profileActivity4.s2 = (cn.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || cn.E1()) ? false : true;
                                    profileActivity4.M2 = null;
                                    profileActivity4.N2 = null;
                                    r79 r79Var2 = profileActivity4.r0;
                                    r79Var2.L0 = true;
                                    r79Var2.O0 = profileActivity4.O2;
                                    r79Var2.u1 = null;
                                    r79Var2.v1 = null;
                                    r79Var2.setCreateThumbFromParent(false);
                                    profileActivity4.B4(true);
                                    profileActivity4.Z3(false, true);
                                    j38 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = pq7.A5;
                                    notificationCenter.k(2, Integer.valueOf(pq7.A5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(xo6.M0(2131752532, null), new qf8((byte) 16));
                efVar2.show();
                TextView textView3 = (TextView) efVar2.d(-1);
                if (textView3 != null) {
                    n9c.X(textView3, l8c.k7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                gt9.B0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.t1) {
                    profileActivity.presentFragment(wic.m0(profileActivity.i1, profileActivity.j1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j2 = profileActivity.i1;
                if (j2 != 0) {
                    bundle3.putLong("chat_id", j2);
                } else if (profileActivity.v2) {
                    bundle3.putLong("user_id", profileActivity.h1);
                }
                jd2 jd2Var = new jd2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.y2;
                if (chatFull != null) {
                    jd2Var.y0(chatFull);
                } else {
                    jd2Var.z0(profileActivity.z2);
                }
                profileActivity.presentFragment(jd2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User a23 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                if (a23 != null) {
                    Bundle k2 = rl4.k(2, "onlySelect", "dialogsType", true);
                    k2.putBoolean("resetDelegate", false);
                    k2.putBoolean("closeFragment", false);
                    gq3 gq3Var2 = new gq3(k2);
                    gq3Var2.H2 = new kl8((Object) this, (Object) a23, (Object) gq3Var2, (byte) 3);
                    profileActivity.presentFragment(gq3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.s3();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.H2 != null) {
                        j = km3.E(r0.id);
                    } else {
                        j = profileActivity.h1;
                        if (j == 0) {
                            long j3 = profileActivity.i1;
                            if (j3 == 0) {
                                return;
                            } else {
                                j = -j3;
                            }
                        }
                    }
                    x57 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = x57.X1;
                    mediaDataController.A0(j, 0, null);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            }
            if (i != 15) {
                i2 = 16;
                if (i != 16) {
                    if (i == 17) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("chat_id", profileActivity.i1);
                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle4.putBoolean("open_search", true);
                        qk2 qk2Var = new qk2(bundle4);
                        qk2Var.J0(profileActivity.y2);
                        profileActivity.presentFragment(qk2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.v3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(llb.l0(profileActivity.getMessagesController().N0(Long.valueOf(profileActivity.i1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.z3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.p3();
                        return;
                    }
                    if (i == 48) {
                        thd thdVar = new thd(profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1)));
                        thdVar.j0 = true;
                        profileActivity.presentFragment(thdVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle i13 = dg9.i(2, TeXSymbolParser.TYPE_ATTR);
                        i13.putLong("dialog_id", -profileActivity.i1);
                        f07 f07Var = new f07(i13, null);
                        f07Var.c = profileActivity.y2;
                        profileActivity.presentFragment(f07Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M02 = xo6.M0(2131754031, null);
                        ef efVar3 = alertDialog$Builder3.a;
                        efVar3.V = M02;
                        efVar3.X = xo6.M0(2131754032, null);
                        alertDialog$Builder3.j(xo6.M0(2131744365, null), new we(this) { // from class: i89
                            public final /* synthetic */ k89 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // we
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void y(ef efVar32, int i132) {
                                hx5 hx5Var;
                                hx5 hx5Var2;
                                hx5 hx5Var3;
                                hx5 hx5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                yp7 yp7Var;
                                TLRPC.Photo photo;
                                byte b5 = b;
                                k89 k89Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = k89Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                        profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                        profileActivity2.M1 = (byte) 0;
                                        hx5Var = ((e) profileActivity2).parentLayout;
                                        if (hx5Var != null) {
                                            hx5Var2 = ((e) profileActivity2).parentLayout;
                                            if (hx5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < hx5Var3.getFragmentStack().size(); i16++) {
                                                    hx5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) hx5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof yx1) && ((yx1) eVar).c() == profileActivity2.j1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new d61(p41.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, xo6.J0(1, "TopicsDeleted")).j();
                                        }
                                        efVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = k89Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (pq7.v1(i14).A2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.m1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().a2(Long.valueOf(profileActivity3.h1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = k89Var.b;
                                        int realPosition = profileActivity4.r0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.z2;
                                        if (profileActivity4.M2 == null || realPosition != 0) {
                                            if (profileActivity4.E5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().p2(userFull, true);
                                                profileActivity4.B4(false);
                                            }
                                            if (profileActivity4.r0.getRealCount() == 1) {
                                                profileActivity4.Q3(true);
                                            }
                                            if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize y = ok4.y(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize y2 = ok4.y(F2.sizes, 1000, false, null, false);
                                                    if (y != null && y2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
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
                                                et7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new jr7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                            }
                                            r79 r79Var = profileActivity4.r0;
                                            ArrayList arrayList2 = r79Var.b1;
                                            ArrayList arrayList3 = r79Var.Z0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (yp7Var = r79Var.W0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    r79Var.Y0.remove(realPosition);
                                                    r79Var.X0.remove(realPosition);
                                                    r79Var.a1.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    r79Var.c1.remove(realPosition);
                                                    r79Var.d1.remove(realPosition);
                                                    r79Var.e1.remove(realPosition);
                                                    r79Var.h1.delete(realPosition);
                                                    r79Var.f1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        r79Var.T0 = (xz5) arrayList2.get(0);
                                                        r79Var.U0 = null;
                                                        r79Var.V0 = null;
                                                    }
                                                    r79Var.H0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    yp7Var.e(photo2.id);
                                                    z = true;
                                                }
                                            }
                                            if (z || profileActivity4.r0.getRealCount() <= 0) {
                                                profileActivity4.r0.setVisibility(8);
                                                profileActivity4.i0.setForegroundAlpha(1.0f);
                                                profileActivity4.b0.setVisibility(0);
                                                profileActivity4.L0 = true;
                                                View m = profileActivity4.c.m(0);
                                                if (m != null) {
                                                    profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), m93.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.u0.a();
                                            if (profileActivity4.D6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                            }
                                            profileActivity4.s2 = (cn.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || cn.E1()) ? false : true;
                                            profileActivity4.M2 = null;
                                            profileActivity4.N2 = null;
                                            r79 r79Var2 = profileActivity4.r0;
                                            r79Var2.L0 = true;
                                            r79Var2.O0 = profileActivity4.O2;
                                            r79Var2.u1 = null;
                                            r79Var2.v1 = null;
                                            r79Var2.setCreateThumbFromParent(false);
                                            profileActivity4.B4(true);
                                            profileActivity4.Z3(false, true);
                                            j38 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = pq7.A5;
                                            notificationCenter.k(2, Integer.valueOf(pq7.A5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(xo6.M0(2131752532, null), null);
                        profileActivity.showDialog(efVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        sw0.l(i9, profileActivity.h1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || g41.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            r79 r79Var = profileActivity.r0;
                            xz5 D = r79Var.D(r79Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                ok4.I(i8);
                                File M = ok4.M(D.f, z ? "mp4" : null, true, true);
                                if (z && !M.exists()) {
                                    M = new File(ok4.B(0), ok4.t("mp4", D.f));
                                }
                                if (M.exists()) {
                                    MediaController.b0(M.toString(), profileActivity.getParentActivity(), 0, null, null, new va((byte) 5, this, z));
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
                        dl8 dl8Var = new dl8();
                        dl8Var.L = profileActivity;
                        profileActivity.presentFragment(dl8Var);
                        return;
                    }
                    if (i == 42) {
                        if (cn.g(profileActivity.getMessagesController().S2 + "/" + uwc.p(profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1))))) {
                            d61.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new ai1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new hv6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (pq7.v1(i3).A2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.r0.getRealPosition();
                            xz5 D2 = profileActivity.r0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                ok4.I(i4);
                                Drawable[] drawableArr = PhotoViewer.i9;
                                File M2 = ok4.M(D2.f, PhotoViewer.o0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    xz5 G = profileActivity.r0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    ok4.I(i5);
                                    str = ok4.M(G == null ? null : G.f, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.u0.p(M2.getAbsolutePath(), str, r9);
                                return;
                            }
                            return;
                        }
                        if (i != 35) {
                            if (i == 36) {
                                profileActivity.u3();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        r79 r79Var2 = profileActivity.r0;
                        xz5 D3 = r79Var2.D(r79Var2.getRealPosition());
                        if (D3 != null) {
                            byte b5 = D3.p;
                            ef efVar4 = alertDialog$Builder4.a;
                            if (b5 == 2) {
                                r6 = 0;
                                efVar4.V = xo6.M0(2131754036, null);
                                efVar4.X = xo6.M0(2131754038, null);
                            } else {
                                r6 = 0;
                                efVar4.V = xo6.M0(2131754047, null);
                                efVar4.X = xo6.M0(2131754049, null);
                            }
                            final byte b6 = 2;
                            alertDialog$Builder4.j(xo6.M0(2131751521, r6), new we(this) { // from class: i89
                                public final /* synthetic */ k89 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // we
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void y(ef efVar32, int i132) {
                                    hx5 hx5Var;
                                    hx5 hx5Var2;
                                    hx5 hx5Var3;
                                    hx5 hx5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    yp7 yp7Var;
                                    TLRPC.Photo photo;
                                    byte b52 = b6;
                                    k89 k89Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = k89Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                            profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                            profileActivity2.M1 = (byte) 0;
                                            hx5Var = ((e) profileActivity2).parentLayout;
                                            if (hx5Var != null) {
                                                hx5Var2 = ((e) profileActivity2).parentLayout;
                                                if (hx5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < hx5Var3.getFragmentStack().size(); i16++) {
                                                        hx5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) hx5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof yx1) && ((yx1) eVar).c() == profileActivity2.j1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new d61(p41.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, xo6.J0(1, "TopicsDeleted")).j();
                                            }
                                            efVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = k89Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (pq7.v1(i14).A2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.m1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().a2(Long.valueOf(profileActivity3.h1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = k89Var.b;
                                            int realPosition2 = profileActivity4.r0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.r0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.z2;
                                            if (profileActivity4.M2 == null || realPosition2 != 0) {
                                                if (profileActivity4.E5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().p2(userFull, true);
                                                    profileActivity4.B4(false);
                                                }
                                                if (profileActivity4.r0.getRealCount() == 1) {
                                                    profileActivity4.Q3(true);
                                                }
                                                if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize y = ok4.y(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize y2 = ok4.y(F2.sizes, 1000, false, null, false);
                                                        if (y != null && y2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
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
                                                    et7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new jr7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                                }
                                                r79 r79Var3 = profileActivity4.r0;
                                                ArrayList arrayList2 = r79Var3.b1;
                                                ArrayList arrayList3 = r79Var3.Z0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (yp7Var = r79Var3.W0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        r79Var3.Y0.remove(realPosition2);
                                                        r79Var3.X0.remove(realPosition2);
                                                        r79Var3.a1.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        r79Var3.c1.remove(realPosition2);
                                                        r79Var3.d1.remove(realPosition2);
                                                        r79Var3.e1.remove(realPosition2);
                                                        r79Var3.h1.delete(realPosition2);
                                                        r79Var3.f1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            r79Var3.T0 = (xz5) arrayList2.get(0);
                                                            r79Var3.U0 = null;
                                                            r79Var3.V0 = null;
                                                        }
                                                        r79Var3.H0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        yp7Var.e(photo2.id);
                                                        z2 = true;
                                                    }
                                                }
                                                if (z2 || profileActivity4.r0.getRealCount() <= 0) {
                                                    profileActivity4.r0.setVisibility(8);
                                                    profileActivity4.i0.setForegroundAlpha(1.0f);
                                                    profileActivity4.b0.setVisibility(0);
                                                    profileActivity4.L0 = true;
                                                    View m = profileActivity4.c.m(0);
                                                    if (m != null) {
                                                        profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), m93.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.u0.a();
                                                if (profileActivity4.D6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                                }
                                                profileActivity4.s2 = (cn.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || cn.E1()) ? false : true;
                                                profileActivity4.M2 = null;
                                                profileActivity4.N2 = null;
                                                r79 r79Var22 = profileActivity4.r0;
                                                r79Var22.L0 = true;
                                                r79Var22.O0 = profileActivity4.O2;
                                                r79Var22.u1 = null;
                                                r79Var22.v1 = null;
                                                r79Var22.setCreateThumbFromParent(false);
                                                profileActivity4.B4(true);
                                                profileActivity4.Z3(false, true);
                                                j38 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = pq7.A5;
                                                notificationCenter.k(2, Integer.valueOf(pq7.A5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(xo6.M0(2131752532, r6), r6);
                            profileActivity.showDialog(efVar4);
                            TextView textView4 = (TextView) efVar4.d(-1);
                            if (textView4 != null) {
                                n9c.X(textView4, l8c.k7, profileActivity.D0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.r0.getRealPosition();
                    TLRPC.Photo F = profileActivity.r0.F(realPosition2);
                    if (F != null) {
                        r79 r79Var3 = profileActivity.r0;
                        ArrayList arrayList = r79Var3.f1;
                        ArrayList arrayList2 = r79Var3.e1;
                        ArrayList arrayList3 = r79Var3.d1;
                        ArrayList arrayList4 = r79Var3.c1;
                        ArrayList arrayList5 = r79Var3.a1;
                        ArrayList arrayList6 = r79Var3.Y0;
                        ArrayList arrayList7 = r79Var3.b1;
                        ArrayList arrayList8 = r79Var3.Z0;
                        yp7 yp7Var = r79Var3.W0;
                        if (yp7Var != null) {
                            yp7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            r79Var3.g1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = r79Var3.X0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            xz5 xz5Var = (xz5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, xz5Var);
                            xz5 xz5Var2 = (xz5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, xz5Var2);
                            xz5 xz5Var3 = (xz5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, xz5Var3);
                            dzc dzcVar = (dzc) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, dzcVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f);
                            r79Var3.T0 = (xz5) arrayList7.get(0);
                        }
                        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tLMethod_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        hwc userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new zi8(this, userConfig, F, b3));
                        profileActivity.P.m(profileActivity.h1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User a24 = profileActivity.getMessagesController().a2(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize y = ok4.y(F.sizes, 800, false, null, false);
                        if (a24 != null) {
                            TLRPC.PhotoSize y2 = ok4.y(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = a24.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = y2.location;
                            userProfilePhoto.photo_big = y.location;
                            userConfig.v(a24);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            j38.f(i7).k(j38.l0, new Object[0]);
                            profileActivity.B4(true);
                        }
                        r79 r79Var4 = profileActivity.r0;
                        r79Var4.H0.g();
                        r79Var4.L();
                        return;
                    }
                    return;
                }
            } else {
                i2 = 16;
            }
            profileActivity.o3(i == i2);
        }
    }
}
