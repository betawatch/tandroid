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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h19 extends c6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public h19(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, re] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // c6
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
        sqa sqaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                e09 e09Var = profileActivity.R;
                if (e09Var == null || (sqaVar = e09Var.z0) == null || !sqaVar.s0) {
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
                k2d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b2.id);
                bundle.putBoolean("addContact", true);
                cw2 cw2Var = new cw2(bundle, profileActivity.D0);
                cw2Var.S = new zz8(profileActivity, b2);
                profileActivity.presentFragment(cw2Var);
                return;
            }
            if (i == 3) {
                Bundle k = sh4.k(3, "onlySelect", "dialogsType", true);
                k.putString("selectAlertString", fj6.M0(2131745153, null));
                k.putString("selectAlertStringGroup", fj6.M0(2131745154, null));
                an3 an3Var = new an3(k);
                an3Var.H2 = profileActivity;
                profileActivity.presentFragment(an3Var);
                return;
            }
            byte b3 = 4;
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new cw2(bundle2, profileActivity.D0));
                return;
            }
            byte b4 = 19;
            if (i == 5) {
                k2d b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b22 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                String M0 = fj6.M0(2131751475, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131754056, null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new ve8(this, b22, b4));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                profileActivity.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, profileActivity.D0);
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
                    new dv8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                ule uleVar = profileActivity.D0;
                gz8 gz8Var = new gz8(this, b3);
                Pattern pattern = qk.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    dz0 h = y69.h(1, null, context, false);
                    qy0 qy0Var = h.z0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    lc9 lc9Var = new lc9(context);
                    linearLayout.addView(lc9Var, euh.t(ex7.u1, ex7.u1, 17, 0, 21, 0, 11));
                    lc9Var.f(R.raw.raised_hand, ex7.u1, ex7.u1, null);
                    lc9Var.setAutoRepeat(false);
                    lc9Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(nm.o());
                    textView2.setGravity(17);
                    textView2.setText(fj6.M0(2131751345, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = yle.A6;
                    ane.X(textView2, i12, uleVar);
                    linearLayout.addView(textView2, euh.t(-1, -2, 17, 20, 0, 20, 14));
                    ev8 ev8Var = new ev8(context, uleVar);
                    ev8Var.a.l(fj6.M0(2131751344, null), false);
                    ev8Var.b.setText(fj6.M0(2131751341, null));
                    ev8Var.d.setVisibility(8);
                    ImageView imageView = ev8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    ane.s(imageView, i12, uleVar, mode);
                    linearLayout.addView(ev8Var, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    ev8 ev8Var2 = new ev8(context, uleVar);
                    ev8Var2.a.l(fj6.M0(2131751343, null), false);
                    ev8Var2.b.setText(fj6.M0(2131751340, null));
                    ev8Var2.d.setVisibility(8);
                    ImageView imageView2 = ev8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    ane.s(imageView2, i12, uleVar, mode);
                    linearLayout.addView(ev8Var2, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    ev8 ev8Var3 = new ev8(context, uleVar);
                    ev8Var3.a.l(fj6.M0(2131751342, null), false);
                    ev8Var3.b.setText(fj6.M0(2131751339, null));
                    ev8Var3.d.setVisibility(8);
                    ImageView imageView3 = ev8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    ane.s(imageView3, i12, uleVar, mode);
                    linearLayout.addView(ev8Var3, euh.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    w61 w61Var = new w61(uleVar, context, true);
                    w61Var.setOnClickListener(new s(zArr, qy0Var, (byte) 16));
                    w61Var.f();
                    w61Var.i(fj6.M0(2131751346, null), false, true);
                    linearLayout.addView(w61Var, euh.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.Q = linearLayout;
                    h.show();
                    h.m(new pg2(zArr, gz8Var, (byte) 25));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().w5(profileActivity.h1, 0, false, new mq2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = fj6.J0(1, "DeleteTopics");
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = J0;
                i10 = ((e) profileActivity).currentAccount;
                final byte b5 = 0;
                TLRPC.TL_forumTopic g = mk7.w1(i10).m4.g(profileActivity.i1, profileActivity.j1);
                zeVar2.X = fj6.a0("DeleteSelectedTopic", null, 2131751421, g == null ? "topic" : g.title);
                alertDialog$Builder2.j(fj6.M0(2131751521, null), new re(this) { // from class: f19
                    public final /* synthetic */ h19 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // re
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void u(ze zeVar3, int i13) {
                        lr5 lr5Var;
                        lr5 lr5Var2;
                        lr5 lr5Var3;
                        lr5 lr5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        vj7 vj7Var;
                        TLRPC.Photo photo;
                        byte b6 = b5;
                        h19 h19Var = this.b;
                        switch (b6) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = h19Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                profileActivity2.M1 = (byte) 0;
                                lr5Var = ((e) profileActivity2).parentLayout;
                                if (lr5Var != null) {
                                    lr5Var2 = ((e) profileActivity2).parentLayout;
                                    if (lr5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < lr5Var3.getFragmentStack().size(); i16++) {
                                            lr5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) lr5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof yv1) && ((yv1) eVar).b() == profileActivity2.j1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new v41(i31.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, fj6.J0(1, "TopicsDeleted")).j();
                                }
                                zeVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = h19Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (mk7.w1(i14).B2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    csg.b(i15);
                                    break;
                                } else {
                                    profileActivity3.m1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = h19Var.b;
                                int realPosition = profileActivity4.r0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                l2d l2dVar = profileActivity4.z2;
                                if (profileActivity4.M2 == null || realPosition != 0) {
                                    if (profileActivity4.E5 && F != null && l2dVar != null && (photo = l2dVar.fallback_photo) != null && photo.id == F.id) {
                                        l2dVar.fallback_photo = null;
                                        l2dVar.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().r2(l2dVar, true);
                                        profileActivity4.B4(false);
                                    }
                                    if (profileActivity4.r0.getRealCount() == 1) {
                                        profileActivity4.Q3(true);
                                    }
                                    if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize y = pg4.y(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize y2 = pg4.y(F2.sizes, 1000, false, null, false);
                                            if (y != null && y2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                        }
                                        profileActivity4.getMessagesController().k0(null);
                                    } else {
                                        w8c w8cVar = new w8c((byte) 0);
                                        w8cVar.id = F.id;
                                        w8cVar.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        w8cVar.file_reference = bArr;
                                        if (bArr == null) {
                                            w8cVar.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().k0(w8cVar);
                                        cn7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new dl7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                    }
                                    af5 af5Var = profileActivity4.r0;
                                    ArrayList arrayList2 = af5Var.b1;
                                    ArrayList arrayList3 = af5Var.Z0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (vj7Var = af5Var.W0) == null) {
                                            arrayList3.remove(realPosition);
                                            af5Var.Y0.remove(realPosition);
                                            af5Var.X0.remove(realPosition);
                                            af5Var.a1.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            af5Var.c1.remove(realPosition);
                                            af5Var.d1.remove(realPosition);
                                            af5Var.e1.remove(realPosition);
                                            af5Var.h1.delete(realPosition);
                                            af5Var.f1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                af5Var.T0 = (au5) arrayList2.get(0);
                                                af5Var.U0 = null;
                                                af5Var.V0 = null;
                                            }
                                            af5Var.H0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            vj7Var.e(photo2.id);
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
                                            profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), i63.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.u0.a();
                                    if (profileActivity4.D6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                    }
                                    profileActivity4.s2 = (nm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || nm.E1()) ? false : true;
                                    profileActivity4.M2 = null;
                                    profileActivity4.N2 = null;
                                    af5 af5Var2 = profileActivity4.r0;
                                    af5Var2.L0 = true;
                                    af5Var2.O0 = profileActivity4.O2;
                                    af5Var2.u1 = null;
                                    af5Var2.v1 = null;
                                    af5Var2.setCreateThumbFromParent(false);
                                    profileActivity4.B4(true);
                                    profileActivity4.Z3(false, true);
                                    ex7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = mk7.A5;
                                    notificationCenter.k(2, Integer.valueOf(mk7.A5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(fj6.M0(2131752532, null), new s98((byte) 15));
                zeVar2.show();
                TextView textView3 = (TextView) zeVar2.d(-1);
                if (textView3 != null) {
                    ane.X(textView3, yle.k7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                ml9.B0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.t1) {
                    profileActivity.presentFragment(cwe.n0(profileActivity.i1, profileActivity.j1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j2 = profileActivity.i1;
                if (j2 != 0) {
                    bundle3.putLong("chat_id", j2);
                } else if (profileActivity.v2) {
                    bundle3.putLong("user_id", profileActivity.h1);
                }
                bb2 bb2Var = new bb2(bundle3);
                dxb dxbVar = profileActivity.y2;
                if (dxbVar != null) {
                    bb2Var.y0(dxbVar);
                } else {
                    bb2Var.z0(profileActivity.z2);
                }
                profileActivity.presentFragment(bb2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                k2d b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b23 != null) {
                    Bundle k2 = sh4.k(2, "onlySelect", "dialogsType", true);
                    k2.putBoolean("resetDelegate", false);
                    k2.putBoolean("closeFragment", false);
                    an3 an3Var2 = new an3(k2);
                    an3Var2.H2 = new ue8((Object) this, (Object) b23, (Object) an3Var2, (byte) 3);
                    profileActivity.presentFragment(an3Var2);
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
                        j = gj3.E(r0.id);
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
                    zz6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = zz6.X1;
                    mediaDataController.A0(j, 0, null);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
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
                        vh2 vh2Var = new vh2(bundle4);
                        vh2Var.J0(profileActivity.y2);
                        profileActivity.presentFragment(vh2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.v3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(sbb.m0(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1)), false));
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
                        gvf gvfVar = new gvf(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)));
                        gvfVar.j0 = true;
                        profileActivity.presentFragment(gvfVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle i13 = y69.i(2, TeXSymbolParser.TYPE_ATTR);
                        i13.putLong("dialog_id", -profileActivity.i1);
                        gu6 gu6Var = new gu6(i13, null);
                        gu6Var.c = profileActivity.y2;
                        profileActivity.presentFragment(gu6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M02 = fj6.M0(2131754031, null);
                        ze zeVar3 = alertDialog$Builder3.a;
                        zeVar3.V = M02;
                        zeVar3.X = fj6.M0(2131754032, null);
                        alertDialog$Builder3.j(fj6.M0(2131744335, null), new re(this) { // from class: f19
                            public final /* synthetic */ h19 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // re
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void u(ze zeVar32, int i132) {
                                lr5 lr5Var;
                                lr5 lr5Var2;
                                lr5 lr5Var3;
                                lr5 lr5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                vj7 vj7Var;
                                TLRPC.Photo photo;
                                byte b6 = b;
                                h19 h19Var = this.b;
                                switch (b6) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = h19Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                        profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                        profileActivity2.M1 = (byte) 0;
                                        lr5Var = ((e) profileActivity2).parentLayout;
                                        if (lr5Var != null) {
                                            lr5Var2 = ((e) profileActivity2).parentLayout;
                                            if (lr5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < lr5Var3.getFragmentStack().size(); i16++) {
                                                    lr5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) lr5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof yv1) && ((yv1) eVar).b() == profileActivity2.j1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new v41(i31.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, fj6.J0(1, "TopicsDeleted")).j();
                                        }
                                        zeVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = h19Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (mk7.w1(i14).B2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            csg.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.m1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = h19Var.b;
                                        int realPosition = profileActivity4.r0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                        l2d l2dVar = profileActivity4.z2;
                                        if (profileActivity4.M2 == null || realPosition != 0) {
                                            if (profileActivity4.E5 && F != null && l2dVar != null && (photo = l2dVar.fallback_photo) != null && photo.id == F.id) {
                                                l2dVar.fallback_photo = null;
                                                l2dVar.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().r2(l2dVar, true);
                                                profileActivity4.B4(false);
                                            }
                                            if (profileActivity4.r0.getRealCount() == 1) {
                                                profileActivity4.Q3(true);
                                            }
                                            if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize y = pg4.y(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize y2 = pg4.y(F2.sizes, 1000, false, null, false);
                                                    if (y != null && y2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                    }
                                                } else {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                }
                                                profileActivity4.getMessagesController().k0(null);
                                            } else {
                                                w8c w8cVar = new w8c((byte) 0);
                                                w8cVar.id = F.id;
                                                w8cVar.access_hash = F.access_hash;
                                                byte[] bArr = F.file_reference;
                                                w8cVar.file_reference = bArr;
                                                if (bArr == null) {
                                                    w8cVar.file_reference = new byte[0];
                                                }
                                                profileActivity4.getMessagesController().k0(w8cVar);
                                                cn7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new dl7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                            }
                                            af5 af5Var = profileActivity4.r0;
                                            ArrayList arrayList2 = af5Var.b1;
                                            ArrayList arrayList3 = af5Var.Z0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (vj7Var = af5Var.W0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    af5Var.Y0.remove(realPosition);
                                                    af5Var.X0.remove(realPosition);
                                                    af5Var.a1.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    af5Var.c1.remove(realPosition);
                                                    af5Var.d1.remove(realPosition);
                                                    af5Var.e1.remove(realPosition);
                                                    af5Var.h1.delete(realPosition);
                                                    af5Var.f1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        af5Var.T0 = (au5) arrayList2.get(0);
                                                        af5Var.U0 = null;
                                                        af5Var.V0 = null;
                                                    }
                                                    af5Var.H0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    vj7Var.e(photo2.id);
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
                                                    profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), i63.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.u0.a();
                                            if (profileActivity4.D6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                            }
                                            profileActivity4.s2 = (nm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || nm.E1()) ? false : true;
                                            profileActivity4.M2 = null;
                                            profileActivity4.N2 = null;
                                            af5 af5Var2 = profileActivity4.r0;
                                            af5Var2.L0 = true;
                                            af5Var2.O0 = profileActivity4.O2;
                                            af5Var2.u1 = null;
                                            af5Var2.v1 = null;
                                            af5Var2.setCreateThumbFromParent(false);
                                            profileActivity4.B4(true);
                                            profileActivity4.Z3(false, true);
                                            ex7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = mk7.A5;
                                            notificationCenter.k(2, Integer.valueOf(mk7.A5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
                        profileActivity.showDialog(zeVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        nv0.l(i9, profileActivity.h1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || z21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            af5 af5Var = profileActivity.r0;
                            au5 D = af5Var.D(af5Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                pg4.I(i8);
                                File M = pg4.M(D.f, z ? "mp4" : null, true, true);
                                if (z && !M.exists()) {
                                    M = new File(pg4.B(0), pg4.t("mp4", D.f));
                                }
                                if (M.exists()) {
                                    MediaController.b0(M.toString(), profileActivity.getParentActivity(), 0, null, null, new ta(this, z, (byte) 5));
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
                        ne8 ne8Var = new ne8();
                        ne8Var.L = profileActivity;
                        profileActivity.presentFragment(ne8Var);
                        return;
                    }
                    if (i == 42) {
                        if (nm.g(profileActivity.getMessagesController().S2 + "/" + faf.p(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))))) {
                            v41.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new ng1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new np6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (mk7.w1(i3).B2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                csg.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.r0.getRealPosition();
                            au5 D2 = profileActivity.r0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                pg4.I(i4);
                                Drawable[] drawableArr = PhotoViewer.m9;
                                File M2 = pg4.M(D2.f, PhotoViewer.p0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    au5 G = profileActivity.r0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    pg4.I(i5);
                                    str = pg4.M(G == null ? null : G.f, PhotoViewer.p0(G), true, true).getAbsolutePath();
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
                        af5 af5Var2 = profileActivity.r0;
                        au5 D3 = af5Var2.D(af5Var2.getRealPosition());
                        if (D3 != null) {
                            byte b6 = D3.p;
                            ze zeVar4 = alertDialog$Builder4.a;
                            if (b6 == 2) {
                                r6 = 0;
                                zeVar4.V = fj6.M0(2131754036, null);
                                zeVar4.X = fj6.M0(2131754038, null);
                            } else {
                                r6 = 0;
                                zeVar4.V = fj6.M0(2131754047, null);
                                zeVar4.X = fj6.M0(2131754049, null);
                            }
                            final byte b7 = 2;
                            alertDialog$Builder4.j(fj6.M0(2131751521, r6), new re(this) { // from class: f19
                                public final /* synthetic */ h19 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // re
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void u(ze zeVar32, int i132) {
                                    lr5 lr5Var;
                                    lr5 lr5Var2;
                                    lr5 lr5Var3;
                                    lr5 lr5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    vj7 vj7Var;
                                    TLRPC.Photo photo;
                                    byte b62 = b7;
                                    h19 h19Var = this.b;
                                    switch (b62) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = h19Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                            profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                            profileActivity2.M1 = (byte) 0;
                                            lr5Var = ((e) profileActivity2).parentLayout;
                                            if (lr5Var != null) {
                                                lr5Var2 = ((e) profileActivity2).parentLayout;
                                                if (lr5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < lr5Var3.getFragmentStack().size(); i16++) {
                                                        lr5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) lr5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof yv1) && ((yv1) eVar).b() == profileActivity2.j1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new v41(i31.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, fj6.J0(1, "TopicsDeleted")).j();
                                            }
                                            zeVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = h19Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (mk7.w1(i14).B2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                csg.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.m1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = h19Var.b;
                                            int realPosition2 = profileActivity4.r0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.r0.F(realPosition2);
                                            l2d l2dVar = profileActivity4.z2;
                                            if (profileActivity4.M2 == null || realPosition2 != 0) {
                                                if (profileActivity4.E5 && F != null && l2dVar != null && (photo = l2dVar.fallback_photo) != null && photo.id == F.id) {
                                                    l2dVar.fallback_photo = null;
                                                    l2dVar.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().r2(l2dVar, true);
                                                    profileActivity4.B4(false);
                                                }
                                                if (profileActivity4.r0.getRealCount() == 1) {
                                                    profileActivity4.Q3(true);
                                                }
                                                if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize y = pg4.y(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize y2 = pg4.y(F2.sizes, 1000, false, null, false);
                                                        if (y != null && y2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                        }
                                                    } else {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                    }
                                                    profileActivity4.getMessagesController().k0(null);
                                                } else {
                                                    w8c w8cVar = new w8c((byte) 0);
                                                    w8cVar.id = F.id;
                                                    w8cVar.access_hash = F.access_hash;
                                                    byte[] bArr = F.file_reference;
                                                    w8cVar.file_reference = bArr;
                                                    if (bArr == null) {
                                                        w8cVar.file_reference = new byte[0];
                                                    }
                                                    profileActivity4.getMessagesController().k0(w8cVar);
                                                    cn7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new dl7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                                }
                                                af5 af5Var3 = profileActivity4.r0;
                                                ArrayList arrayList2 = af5Var3.b1;
                                                ArrayList arrayList3 = af5Var3.Z0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (vj7Var = af5Var3.W0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        af5Var3.Y0.remove(realPosition2);
                                                        af5Var3.X0.remove(realPosition2);
                                                        af5Var3.a1.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        af5Var3.c1.remove(realPosition2);
                                                        af5Var3.d1.remove(realPosition2);
                                                        af5Var3.e1.remove(realPosition2);
                                                        af5Var3.h1.delete(realPosition2);
                                                        af5Var3.f1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            af5Var3.T0 = (au5) arrayList2.get(0);
                                                            af5Var3.U0 = null;
                                                            af5Var3.V0 = null;
                                                        }
                                                        af5Var3.H0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        vj7Var.e(photo2.id);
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
                                                        profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), i63.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.u0.a();
                                                if (profileActivity4.D6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                                }
                                                profileActivity4.s2 = (nm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || nm.E1()) ? false : true;
                                                profileActivity4.M2 = null;
                                                profileActivity4.N2 = null;
                                                af5 af5Var22 = profileActivity4.r0;
                                                af5Var22.L0 = true;
                                                af5Var22.O0 = profileActivity4.O2;
                                                af5Var22.u1 = null;
                                                af5Var22.v1 = null;
                                                af5Var22.setCreateThumbFromParent(false);
                                                profileActivity4.B4(true);
                                                profileActivity4.Z3(false, true);
                                                ex7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = mk7.A5;
                                                notificationCenter.k(2, Integer.valueOf(mk7.A5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(fj6.M0(2131752532, r6), r6);
                            profileActivity.showDialog(zeVar4);
                            TextView textView4 = (TextView) zeVar4.d(-1);
                            if (textView4 != null) {
                                ane.X(textView4, yle.k7, profileActivity.D0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.r0.getRealPosition();
                    TLRPC.Photo F = profileActivity.r0.F(realPosition2);
                    if (F != null) {
                        af5 af5Var3 = profileActivity.r0;
                        ArrayList arrayList = af5Var3.f1;
                        ArrayList arrayList2 = af5Var3.e1;
                        ArrayList arrayList3 = af5Var3.d1;
                        ArrayList arrayList4 = af5Var3.c1;
                        ArrayList arrayList5 = af5Var3.a1;
                        ArrayList arrayList6 = af5Var3.Y0;
                        ArrayList arrayList7 = af5Var3.b1;
                        ArrayList arrayList8 = af5Var3.Z0;
                        vj7 vj7Var = af5Var3.W0;
                        if (vj7Var != null) {
                            vj7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            af5Var3.g1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = af5Var3.X0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            au5 au5Var = (au5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, au5Var);
                            au5 au5Var2 = (au5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, au5Var2);
                            au5 au5Var3 = (au5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, au5Var3);
                            ncf ncfVar = (ncf) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, ncfVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f);
                            af5Var3.T0 = (au5) arrayList7.get(0);
                        }
                        zbe zbeVar = new zbe();
                        w8c w8cVar = new w8c((byte) 0);
                        zbeVar.id = w8cVar;
                        w8cVar.id = F.id;
                        w8cVar.access_hash = F.access_hash;
                        w8cVar.file_reference = F.file_reference;
                        t9f userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(zbeVar, new pc8((Object) this, (Object) userConfig, (Object) F, (byte) 8));
                        profileActivity.P.m(profileActivity.h1, F.video_sizes.isEmpty() ? null : 1, 22);
                        k2d b24 = profileActivity.getMessagesController().b2(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize y = pg4.y(F.sizes, 800, false, null, false);
                        if (b24 != null) {
                            TLRPC.PhotoSize y2 = pg4.y(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = b24.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = y2.location;
                            userProfilePhoto.photo_big = y.location;
                            userConfig.v(b24);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            ex7.f(i7).k(ex7.l0, new Object[0]);
                            profileActivity.B4(true);
                        }
                        af5 af5Var4 = profileActivity.r0;
                        af5Var4.H0.g();
                        af5Var4.L();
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
