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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n79 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public n79(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String, we] */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // d6
    public final void b(int i) {
        long j;
        int i2;
        ?? r7;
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
        yya yyaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                g69 g69Var = profileActivity.R;
                if (g69Var == null || (yyaVar = g69Var.z0) == null || !yyaVar.s0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.c4();
                    return;
                }
            }
            final byte b = 2;
            if (i == 2) {
                profileActivity.n3(false);
                return;
            }
            final byte b2 = 1;
            if (i == 1) {
                TLRPC.User b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b22.id);
                bundle.putBoolean("addContact", true);
                zy2 zy2Var = new zy2(bundle, profileActivity.D0);
                zy2Var.S = new b69(profileActivity, b22);
                profileActivity.presentFragment(zy2Var);
                return;
            }
            if (i == 3) {
                Bundle k = pl4.k(3, "onlySelect", "dialogsType", true);
                k.putString("selectAlertString", uo6.M0(2131745186, null));
                k.putString("selectAlertStringGroup", uo6.M0(2131745187, null));
                eq3 eq3Var = new eq3(k);
                eq3Var.H2 = profileActivity;
                profileActivity.presentFragment(eq3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new zy2(bundle2, profileActivity.D0));
                return;
            }
            byte b3 = 17;
            if (i == 5) {
                TLRPC.User b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b23 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                String M0 = uo6.M0(2131751475, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131754056, null);
                alertDialog$Builder.j(uo6.M0(2131751521, null), new nk8(this, b23, b3));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                profileActivity.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, profileActivity.D0);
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
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new a19(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                z6c z6cVar = profileActivity.D0;
                s69 s69Var = new s69(this, b2);
                Pattern pattern = el.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    h01 h = hd9.h(1, null, context, false);
                    uz0 uz0Var = h.z0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    yi9 yi9Var = new yi9(context);
                    linearLayout.addView(yi9Var, eff.t(v28.u1, v28.u1, 17, 0, 21, 0, 11));
                    yi9Var.f(R.raw.raised_hand, v28.u1, v28.u1, null);
                    yi9Var.setAutoRepeat(false);
                    yi9Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(cn.o());
                    textView2.setGravity(17);
                    textView2.setText(uo6.M0(2131751345, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = d7c.A6;
                    f8c.X(textView2, i12, z6cVar);
                    linearLayout.addView(textView2, eff.t(-1, -2, 17, 20, 0, 20, 14));
                    b19 b19Var = new b19(context, z6cVar);
                    b19Var.a.l(uo6.M0(2131751344, null), false);
                    b19Var.b.setText(uo6.M0(2131751341, null));
                    b19Var.d.setVisibility(8);
                    ImageView imageView = b19Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    f8c.s(imageView, i12, z6cVar, mode);
                    linearLayout.addView(b19Var, eff.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    b19 b19Var2 = new b19(context, z6cVar);
                    b19Var2.a.l(uo6.M0(2131751343, null), false);
                    b19Var2.b.setText(uo6.M0(2131751340, null));
                    b19Var2.d.setVisibility(8);
                    ImageView imageView2 = b19Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    f8c.s(imageView2, i12, z6cVar, mode);
                    linearLayout.addView(b19Var2, eff.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    b19 b19Var3 = new b19(context, z6cVar);
                    b19Var3.a.l(uo6.M0(2131751342, null), false);
                    b19Var3.b.setText(uo6.M0(2131751339, null));
                    b19Var3.d.setVisibility(8);
                    ImageView imageView3 = b19Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    f8c.s(imageView3, i12, z6cVar, mode);
                    linearLayout.addView(b19Var3, eff.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    d81 d81Var = new d81(z6cVar, context, true);
                    d81Var.setOnClickListener(new s(zArr, uz0Var, (byte) 16));
                    d81Var.f();
                    d81Var.i(uo6.M0(2131751346, null), false, true);
                    linearLayout.addView(d81Var, eff.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.Q = linearLayout;
                    h.show();
                    h.m(new hj2(zArr, s69Var, (byte) 25));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().x5(profileActivity.h1, 0, false, new gt2(profileActivity, r9, b2));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = uo6.J0(1, "DeleteTopics");
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic g = cq7.w1(i10).m4.g(profileActivity.i1, profileActivity.j1);
                final byte b4 = 0;
                efVar2.X = uo6.a0("DeleteSelectedTopic", null, 2131751421, g == null ? "topic" : g.title);
                alertDialog$Builder2.j(uo6.M0(2131751521, null), new we(this) { // from class: l79
                    public final /* synthetic */ n79 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // we
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void y(ef efVar3, int i13) {
                        dx5 dx5Var;
                        dx5 dx5Var2;
                        dx5 dx5Var3;
                        dx5 dx5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        lp7 lp7Var;
                        TLRPC.Photo photo;
                        byte b5 = b4;
                        n79 n79Var = this.b;
                        switch (b5) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = n79Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                profileActivity2.M1 = (byte) 0;
                                dx5Var = ((e) profileActivity2).parentLayout;
                                if (dx5Var != null) {
                                    dx5Var2 = ((e) profileActivity2).parentLayout;
                                    if (dx5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < dx5Var3.getFragmentStack().size(); i16++) {
                                            dx5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) dx5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof wx1) && ((wx1) eVar).c() == profileActivity2.j1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new b61(n41.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, uo6.J0(1, "TopicsDeleted")).j();
                                }
                                efVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = n79Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (cq7.w1(i14).B2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.m1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = n79Var.b;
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
                                            TLRPC.PhotoSize y = mk4.y(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize y2 = mk4.y(F2.sizes, 1000, false, null, false);
                                            if (y != null && y2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                        }
                                        profileActivity4.getMessagesController().k0(null);
                                    } else {
                                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                        tL_inputPhoto.id = F.id;
                                        tL_inputPhoto.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        tL_inputPhoto.file_reference = bArr;
                                        if (bArr == null) {
                                            tL_inputPhoto.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().k0(tL_inputPhoto);
                                        qs7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new vq7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                    }
                                    u69 u69Var = profileActivity4.r0;
                                    ArrayList arrayList2 = u69Var.b1;
                                    ArrayList arrayList3 = u69Var.Z0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (lp7Var = u69Var.W0) == null) {
                                            arrayList3.remove(realPosition);
                                            u69Var.Y0.remove(realPosition);
                                            u69Var.X0.remove(realPosition);
                                            u69Var.a1.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            u69Var.c1.remove(realPosition);
                                            u69Var.d1.remove(realPosition);
                                            u69Var.e1.remove(realPosition);
                                            u69Var.h1.delete(realPosition);
                                            u69Var.f1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                u69Var.T0 = (tz5) arrayList2.get(0);
                                                u69Var.U0 = null;
                                                u69Var.V0 = null;
                                            }
                                            u69Var.H0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            lp7Var.e(photo2.id);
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
                                            profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), k93.h);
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
                                    u69 u69Var2 = profileActivity4.r0;
                                    u69Var2.L0 = true;
                                    u69Var2.O0 = profileActivity4.O2;
                                    u69Var2.u1 = null;
                                    u69Var2.v1 = null;
                                    u69Var2.setCreateThumbFromParent(false);
                                    profileActivity4.B4(true);
                                    profileActivity4.Z3(false, true);
                                    v28 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = cq7.A5;
                                    notificationCenter.k(2, Integer.valueOf(cq7.A5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(uo6.M0(2131752532, null), new qe8((byte) 16));
                efVar2.show();
                TextView textView3 = (TextView) efVar2.d(-1);
                if (textView3 != null) {
                    f8c.X(textView3, d7c.k7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                gs9.B0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.t1) {
                    profileActivity.presentFragment(mhc.m0(profileActivity.i1, profileActivity.j1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j2 = profileActivity.i1;
                if (j2 != 0) {
                    bundle3.putLong("chat_id", j2);
                } else if (profileActivity.v2) {
                    bundle3.putLong("user_id", profileActivity.h1);
                }
                id2 id2Var = new id2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.y2;
                if (chatFull != null) {
                    id2Var.y0(chatFull);
                } else {
                    id2Var.z0(profileActivity.z2);
                }
                profileActivity.presentFragment(id2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b24 != null) {
                    Bundle k2 = pl4.k(2, "onlySelect", "dialogsType", true);
                    k2.putBoolean("resetDelegate", false);
                    k2.putBoolean("closeFragment", false);
                    eq3 eq3Var2 = new eq3(k2);
                    eq3Var2.H2 = new jk8((Object) this, (Object) b24, (Object) eq3Var2, (byte) 3);
                    profileActivity.presentFragment(eq3Var2);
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
                        j = im3.E(r0.id);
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
                    i57 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = i57.X1;
                    mediaDataController.A0(j, 0, null);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            }
            if (i == 15) {
                i2 = 16;
            } else {
                if (i != 16) {
                    if (i == 17) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("chat_id", profileActivity.i1);
                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle4.putBoolean("open_search", true);
                        ok2 ok2Var = new ok2(bundle4);
                        ok2Var.J0(profileActivity.y2);
                        profileActivity.presentFragment(ok2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.v3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(mkb.l0(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1)), false));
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
                        kgd kgdVar = new kgd(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)));
                        kgdVar.j0 = true;
                        profileActivity.presentFragment(kgdVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle i13 = hd9.i(2, TeXSymbolParser.TYPE_ATTR);
                        i13.putLong("dialog_id", -profileActivity.i1);
                        qz6 qz6Var = new qz6(i13, null);
                        qz6Var.c = profileActivity.y2;
                        profileActivity.presentFragment(qz6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M02 = uo6.M0(2131754031, null);
                        ef efVar3 = alertDialog$Builder3.a;
                        efVar3.V = M02;
                        efVar3.X = uo6.M0(2131754032, null);
                        alertDialog$Builder3.j(uo6.M0(2131744368, null), new we(this) { // from class: l79
                            public final /* synthetic */ n79 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // we
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void y(ef efVar32, int i132) {
                                dx5 dx5Var;
                                dx5 dx5Var2;
                                dx5 dx5Var3;
                                dx5 dx5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                lp7 lp7Var;
                                TLRPC.Photo photo;
                                byte b5 = b2;
                                n79 n79Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = n79Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                        profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                        profileActivity2.M1 = (byte) 0;
                                        dx5Var = ((e) profileActivity2).parentLayout;
                                        if (dx5Var != null) {
                                            dx5Var2 = ((e) profileActivity2).parentLayout;
                                            if (dx5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < dx5Var3.getFragmentStack().size(); i16++) {
                                                    dx5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) dx5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof wx1) && ((wx1) eVar).c() == profileActivity2.j1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new b61(n41.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, uo6.J0(1, "TopicsDeleted")).j();
                                        }
                                        efVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = n79Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (cq7.w1(i14).B2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.m1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = n79Var.b;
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
                                                    TLRPC.PhotoSize y = mk4.y(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize y2 = mk4.y(F2.sizes, 1000, false, null, false);
                                                    if (y != null && y2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                    }
                                                } else {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                }
                                                profileActivity4.getMessagesController().k0(null);
                                            } else {
                                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                tL_inputPhoto.id = F.id;
                                                tL_inputPhoto.access_hash = F.access_hash;
                                                byte[] bArr = F.file_reference;
                                                tL_inputPhoto.file_reference = bArr;
                                                if (bArr == null) {
                                                    tL_inputPhoto.file_reference = new byte[0];
                                                }
                                                profileActivity4.getMessagesController().k0(tL_inputPhoto);
                                                qs7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new vq7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                            }
                                            u69 u69Var = profileActivity4.r0;
                                            ArrayList arrayList2 = u69Var.b1;
                                            ArrayList arrayList3 = u69Var.Z0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (lp7Var = u69Var.W0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    u69Var.Y0.remove(realPosition);
                                                    u69Var.X0.remove(realPosition);
                                                    u69Var.a1.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    u69Var.c1.remove(realPosition);
                                                    u69Var.d1.remove(realPosition);
                                                    u69Var.e1.remove(realPosition);
                                                    u69Var.h1.delete(realPosition);
                                                    u69Var.f1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        u69Var.T0 = (tz5) arrayList2.get(0);
                                                        u69Var.U0 = null;
                                                        u69Var.V0 = null;
                                                    }
                                                    u69Var.H0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    lp7Var.e(photo2.id);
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
                                                    profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), k93.h);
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
                                            u69 u69Var2 = profileActivity4.r0;
                                            u69Var2.L0 = true;
                                            u69Var2.O0 = profileActivity4.O2;
                                            u69Var2.u1 = null;
                                            u69Var2.v1 = null;
                                            u69Var2.setCreateThumbFromParent(false);
                                            profileActivity4.B4(true);
                                            profileActivity4.Z3(false, true);
                                            v28 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = cq7.A5;
                                            notificationCenter.k(2, Integer.valueOf(cq7.A5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(uo6.M0(2131752532, null), null);
                        profileActivity.showDialog(efVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        rw0.l(i9, profileActivity.h1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || e41.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            u69 u69Var = profileActivity.r0;
                            tz5 D = u69Var.D(u69Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                mk4.I(i8);
                                File M = mk4.M(D.f, z ? "mp4" : null, true, true);
                                if (z && !M.exists()) {
                                    M = new File(mk4.B(0), mk4.t("mp4", D.f));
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
                        ck8 ck8Var = new ck8();
                        ck8Var.L = profileActivity;
                        profileActivity.presentFragment(ck8Var);
                        return;
                    }
                    if (i == 42) {
                        if (cn.g(profileActivity.getMessagesController().S2 + "/" + lvc.p(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))))) {
                            b61.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new yh1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new ev6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (cq7.w1(i3).B2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.r0.getRealPosition();
                            tz5 D2 = profileActivity.r0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                mk4.I(i4);
                                Drawable[] drawableArr = PhotoViewer.i9;
                                File M2 = mk4.M(D2.f, PhotoViewer.o0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    tz5 G = profileActivity.r0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    mk4.I(i5);
                                    str = mk4.M(G == null ? null : G.f, PhotoViewer.o0(G), true, true).getAbsolutePath();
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
                        u69 u69Var2 = profileActivity.r0;
                        tz5 D3 = u69Var2.D(u69Var2.getRealPosition());
                        if (D3 != null) {
                            byte b5 = D3.p;
                            ef efVar4 = alertDialog$Builder4.a;
                            if (b5 == 2) {
                                r7 = 0;
                                efVar4.V = uo6.M0(2131754036, null);
                                efVar4.X = uo6.M0(2131754038, null);
                            } else {
                                r7 = 0;
                                efVar4.V = uo6.M0(2131754047, null);
                                efVar4.X = uo6.M0(2131754049, null);
                            }
                            alertDialog$Builder4.j(uo6.M0(2131751521, r7), new we(this) { // from class: l79
                                public final /* synthetic */ n79 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // we
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void y(ef efVar32, int i132) {
                                    dx5 dx5Var;
                                    dx5 dx5Var2;
                                    dx5 dx5Var3;
                                    dx5 dx5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    lp7 lp7Var;
                                    TLRPC.Photo photo;
                                    byte b52 = b;
                                    n79 n79Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = n79Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                            profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                            profileActivity2.M1 = (byte) 0;
                                            dx5Var = ((e) profileActivity2).parentLayout;
                                            if (dx5Var != null) {
                                                dx5Var2 = ((e) profileActivity2).parentLayout;
                                                if (dx5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < dx5Var3.getFragmentStack().size(); i16++) {
                                                        dx5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) dx5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof wx1) && ((wx1) eVar).c() == profileActivity2.j1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new b61(n41.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, uo6.J0(1, "TopicsDeleted")).j();
                                            }
                                            efVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = n79Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (cq7.w1(i14).B2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.m1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = n79Var.b;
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
                                                        TLRPC.PhotoSize y = mk4.y(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize y2 = mk4.y(F2.sizes, 1000, false, null, false);
                                                        if (y != null && y2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                        }
                                                    } else {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                    }
                                                    profileActivity4.getMessagesController().k0(null);
                                                } else {
                                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                    tL_inputPhoto.id = F.id;
                                                    tL_inputPhoto.access_hash = F.access_hash;
                                                    byte[] bArr = F.file_reference;
                                                    tL_inputPhoto.file_reference = bArr;
                                                    if (bArr == null) {
                                                        tL_inputPhoto.file_reference = new byte[0];
                                                    }
                                                    profileActivity4.getMessagesController().k0(tL_inputPhoto);
                                                    qs7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new vq7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                                }
                                                u69 u69Var3 = profileActivity4.r0;
                                                ArrayList arrayList2 = u69Var3.b1;
                                                ArrayList arrayList3 = u69Var3.Z0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (lp7Var = u69Var3.W0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        u69Var3.Y0.remove(realPosition2);
                                                        u69Var3.X0.remove(realPosition2);
                                                        u69Var3.a1.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        u69Var3.c1.remove(realPosition2);
                                                        u69Var3.d1.remove(realPosition2);
                                                        u69Var3.e1.remove(realPosition2);
                                                        u69Var3.h1.delete(realPosition2);
                                                        u69Var3.f1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            u69Var3.T0 = (tz5) arrayList2.get(0);
                                                            u69Var3.U0 = null;
                                                            u69Var3.V0 = null;
                                                        }
                                                        u69Var3.H0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        lp7Var.e(photo2.id);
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
                                                        profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), k93.h);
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
                                                u69 u69Var22 = profileActivity4.r0;
                                                u69Var22.L0 = true;
                                                u69Var22.O0 = profileActivity4.O2;
                                                u69Var22.u1 = null;
                                                u69Var22.v1 = null;
                                                u69Var22.setCreateThumbFromParent(false);
                                                profileActivity4.B4(true);
                                                profileActivity4.Z3(false, true);
                                                v28 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = cq7.A5;
                                                notificationCenter.k(2, Integer.valueOf(cq7.A5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(uo6.M0(2131752532, r7), r7);
                            profileActivity.showDialog(efVar4);
                            TextView textView4 = (TextView) efVar4.d(-1);
                            if (textView4 != null) {
                                f8c.X(textView4, d7c.k7, profileActivity.D0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.r0.getRealPosition();
                    TLRPC.Photo F = profileActivity.r0.F(realPosition2);
                    if (F != null) {
                        u69 u69Var3 = profileActivity.r0;
                        ArrayList arrayList = u69Var3.f1;
                        ArrayList arrayList2 = u69Var3.e1;
                        ArrayList arrayList3 = u69Var3.d1;
                        ArrayList arrayList4 = u69Var3.c1;
                        ArrayList arrayList5 = u69Var3.a1;
                        ArrayList arrayList6 = u69Var3.Y0;
                        ArrayList arrayList7 = u69Var3.b1;
                        ArrayList arrayList8 = u69Var3.Z0;
                        lp7 lp7Var = u69Var3.W0;
                        if (lp7Var != null) {
                            lp7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            u69Var3.g1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = u69Var3.X0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            tz5 tz5Var = (tz5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, tz5Var);
                            tz5 tz5Var2 = (tz5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, tz5Var2);
                            tz5 tz5Var3 = (tz5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, tz5Var3);
                            vxc vxcVar = (vxc) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, vxcVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f);
                            u69Var3.T0 = (tz5) arrayList7.get(0);
                        }
                        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tLMethod_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        yuc userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new q39(this, userConfig, F, (byte) 5));
                        profileActivity.P.m(profileActivity.h1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User b25 = profileActivity.getMessagesController().b2(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize y = mk4.y(F.sizes, 800, false, null, false);
                        if (b25 != null) {
                            TLRPC.PhotoSize y2 = mk4.y(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = b25.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = y2.location;
                            userProfilePhoto.photo_big = y.location;
                            userConfig.v(b25);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            v28.f(i7).k(v28.l0, new Object[0]);
                            profileActivity.B4(true);
                        }
                        u69 u69Var4 = profileActivity.r0;
                        u69Var4.H0.g();
                        u69Var4.L();
                        return;
                    }
                    return;
                }
                i2 = 16;
            }
            profileActivity.o3(i == i2);
        }
    }
}
