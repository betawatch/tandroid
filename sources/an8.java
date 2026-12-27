// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class an8 extends i9 {
    public boolean c;
    public final /* synthetic */ ua3 d;
    public final /* synthetic */ ewb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ dn8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ fn8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an8(fn8 fn8Var, Context context, ua3 ua3Var, ua3 ua3Var2, ewb ewbVar, boolean z, boolean z2, boolean z3, Context context2, dn8 dn8Var, boolean[] zArr) {
        super(context, ua3Var, true);
        this.x = fn8Var;
        this.d = ua3Var2;
        this.e = ewbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = dn8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:262:0x0148, code lost:
    
        if (r1.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0134, code lost:
    
        if (r8.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0917, code lost:
    
        if (r2.bot_can_edit != false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0942, code lost:
    
        if (r2.delete_stories != false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x094c, code lost:
    
        if (r0.delete_stories != false) goto L341;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b43  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0b0f  */
    /* JADX WARN: Type inference failed for: r1v171, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v4 */
    @Override // i9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        TL_stories.StoryItem storyItem;
        ua3 ua3Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        byte b;
        an8 an8Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        ua3 ua3Var2;
        ewb ewbVar;
        an8 an8Var2;
        ua3 ua3Var3;
        final ewb ewbVar2;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        TL_stories.StoryItem storyItem4;
        final an8 an8Var3;
        ua3 ua3Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        ua3 ua3Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        ArrayList arrayList;
        byte b2;
        ym6 ym6Var;
        TLRPC.GroupCall groupCall;
        ym6 ym6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        Integer num;
        ArrayList arrayList2;
        TLObject tLObject;
        urb urbVar;
        ao[] aoVarArr;
        Integer num2;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet m1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        TLRPC.InputStickerSet m12;
        TL_stories.StoryItem storyItem5;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat O0;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b3;
        ua3 ua3Var6;
        final an8 an8Var4;
        ua3 ua3Var7;
        int i4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str4;
        int i5;
        TLRPC.Chat chat2;
        long j;
        boolean z;
        TLRPC.User user2;
        boolean z2;
        boolean z3;
        Integer num3 = 1;
        fn8 fn8Var = this.x;
        ua3 ua3Var8 = fn8Var.f0;
        en8 en8Var = fn8Var.s1;
        boolean z4 = this.h;
        Context context = this.r;
        final ewb ewbVar3 = this.e;
        final ua3 ua3Var9 = this.d;
        if (z4 || en8Var.b != null) {
            TL_stories.StoryItem storyItem6 = en8Var.a;
            if (en8Var.b != null) {
                storyItem = storyItem6;
                ua3Var = ua3Var9;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, qo6.M0(2131752532, null), false, ua3Var9).setOnClickListener(new vm8(this, (byte) 0));
            } else {
                storyItem = storyItem6;
                ua3Var = ua3Var9;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(fn8Var.g1 || fn8Var.w1.g(fn8Var.f1)) || en8Var.f || (storyItem2 = en8Var.a) == null) {
                an8Var = this;
                storyItem3 = storyItem;
                b = 12;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                y66 y66Var = new y66(actionBarPopupWindow$ActionBarPopupWindowLayout2, ua3Var);
                y66Var.b(R.drawable.ic_ab_back, qo6.M0(2131753710, null), new v03(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                y66Var.k();
                storyItem3 = storyItem;
                bpb A = fn8Var.getStoriesController().A(fn8Var.f1, true);
                bpb A2 = fn8Var.w1.A(fn8Var.f1, false);
                b = 12;
                ua3 ua3Var10 = ua3Var;
                ua3Var = ua3Var10;
                an8Var = this;
                y66.e(y66Var, A, hashSet, A2 != null && A2.a(), new m98((Object) this, (Object) ua3Var, (Object) storyItem2, (byte) 12), new bx0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) ua3Var10, (byte) 16));
                int b4 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(y66Var.I);
                c8 c8Var = new c8(0, ua3Var, fn8Var.getContext(), false, false);
                fn8Var.i3 = c8Var;
                c8Var.k(qo6.M0(2131744258, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = fn8Var.i3;
                c8Var2.T = new um8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b4, (byte) 1);
                c8Var2.setOnClickListener(new vm8(an8Var, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(fn8Var.i3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(ord.B8, ua3Var, fn8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, num3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, tzg.o(-1, 8));
            }
            byte b5 = 13;
            if (fn8Var.g1) {
                boolean isEmpty = storyItem3.privacy.isEmpty();
                int i6 = fn8Var.g2;
                ntb ntbVar = isEmpty ? new ntb(3, i6, new ArrayList()) : new ntb(i6, storyItem3.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                ua3Var2 = ua3Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, qo6.M0(2131742224, null), false, ua3Var2);
                c.setSubtext(ntbVar.toString());
                c.setOnClickListener(new l75(an8Var, ntbVar, storyItem3, b5));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                ua3Var2 = ua3Var;
            }
            an8Var.r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (fn8Var.g1 || an8Var.f) {
                l8 l8Var2 = new l8(ord.B8, ua3Var2, fn8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, num3);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, tzg.o(-1, 8));
            }
            if (fn8Var.G2 || en8Var.f || !((fn8Var.u0() || kq7.w1(fn8Var.g2).r5()) && an8Var.n)) {
                ewbVar = ewbVar3;
                an8Var2 = an8Var;
            } else {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, qo6.M0(fn8Var.u0() ? 2131751211 : 2131751143, null), false, ua3Var2);
                fn8Var.W0 = c2;
                ua3 ua3Var11 = ua3Var2;
                an8 an8Var5 = an8Var;
                hj hjVar = new hj(an8Var5, ua3Var11, an8Var.r, ewbVar3, an8Var.s, (byte) 12);
                an8Var2 = an8Var5;
                ua3Var2 = ua3Var11;
                ewbVar = ewbVar3;
                c2.setOnClickListener(hjVar);
                if (fn8Var.w1.L(fn8Var.f1) && en8Var.e && !pxa.b()) {
                    fn8Var.W0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem7 = en8Var.a;
            if (storyItem7 == null || !en8Var.e || en8Var.f || !(storyItem7.pinned || fn8Var.v0())) {
                ua3Var3 = ua3Var2;
                ewbVar2 = ewbVar;
            } else {
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, qo6.M0(2131744124, null), false, ua3Var2);
                ua3Var3 = ua3Var2;
                Context context2 = an8Var2.r;
                dn8 dn8Var = an8Var2.s;
                an8 an8Var6 = an8Var2;
                ewb ewbVar4 = ewbVar;
                ewbVar2 = ewbVar4;
                c3.setOnClickListener(new hj(an8Var6, context2, storyItem3, ewbVar4, dn8Var, (byte) 13));
            }
            if ((fn8Var.g1 || (fn8Var.h1 && kq7.w1(fn8Var.g2).S1().g(storyItem3.dialogId))) && !en8Var.f) {
                boolean z5 = storyItem3.pinned;
                boolean z6 = !z5;
                if (fn8Var.g1) {
                    if (z5) {
                        str = null;
                        i = 2131754090;
                    } else {
                        i = 2131745471;
                        str = null;
                    }
                    M0 = qo6.M0(i, str);
                } else {
                    M0 = qo6.M0(!z5 ? 2131745472 : 2131745876, null);
                }
                ua3 ua3Var12 = ua3Var3;
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z5 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, ua3Var12);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                storyItem4 = storyItem3;
                an8Var3 = this;
                ua3Var4 = ua3Var12;
                c4.setOnClickListener(new bc3(this, storyItem4, z6, ua3Var12, (byte) 5));
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                storyItem4 = storyItem3;
                ua3Var4 = ua3Var3;
                an8Var3 = this;
            }
            an8Var3.t(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem4);
            if (fn8Var.G2 || en8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                ua3Var5 = ua3Var4;
            } else {
                if (en8Var.e) {
                    i3 = 2131745470;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745501;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                ua3Var5 = ua3Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, qo6.M0(i3, str3), false, ua3Var5).setOnClickListener(new vm8(an8Var3, (byte) 11));
            }
            if (!kq7.w1(fn8Var.g2).T3() && !en8Var.f && !fn8Var.h1) {
                fn8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (fn8Var.h1 && fn8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, qo6.M0(2131751685, null), false, ua3Var5).setOnClickListener(new vm8(an8Var3, b));
            }
            if (fn8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, qo6.M0(2131752925, null), false, ua3Var5).setOnClickListener(new vm8(an8Var3, b5));
            }
            TL_stories.StoryItem storyItem8 = en8Var.a;
            if (storyItem8 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem8.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (ym6Var2 = ym6.Q) != null && ym6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    ym6 ym6Var3 = ym6.Q;
                    boolean z7 = ym6Var3 != null && ym6Var3.r();
                    if (z7) {
                        str2 = null;
                        M02 = qo6.M0(2131743298, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = qo6.M0(2131747948, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, ua3Var5).setOnClickListener(new x6((byte) 6, an8Var3, z7));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, qo6.M0(2131754747, str2), false, ua3Var5).setOnClickListener(new vm8(an8Var3, (byte) 14));
                }
            }
            if (en8Var.f) {
                final byte b6 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, qo6.M0(2131746786, null), false, ua3Var5).setOnClickListener(new View.OnClickListener(an8Var3) { // from class: wm8
                    public final /* synthetic */ an8 b;

                    {
                        this.b = an8Var3;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b6;
                        ewb ewbVar5 = ewbVar2;
                        an8 an8Var7 = this.b;
                        switch (b7) {
                            case 0:
                                an8 an8Var8 = an8Var7.x.X0;
                                if (an8Var8 != null) {
                                    an8Var8.a();
                                }
                                ewbVar5.S();
                                break;
                            default:
                                an8 an8Var9 = an8Var7.x.X0;
                                if (an8Var9 != null) {
                                    an8Var9.a();
                                }
                                ewbVar5.S();
                                break;
                        }
                    }
                });
            }
            if (en8Var.f && (fn8Var.f1 == mfe.h(fn8Var.g2).e() || yg2.w(14, kq7.w1(fn8Var.g2).O0(Long.valueOf(-fn8Var.f1))) || ((ym6Var = ewbVar2.E0) != null && en8Var.i(ym6Var.j()) && (groupCall = ewbVar2.E0.s) != null && groupCall.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, qo6.M0(2131748429, null), false, ua3Var5).setOnClickListener(new xm8(an8Var3, ua3Var5, ewbVar2, (byte) 0));
            }
            if (en8Var.f) {
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, qo6.M0(2131748459, null), false, ua3Var5);
                int i7 = ord.k7;
                c5.i(0.12f, i7);
                c5.d(ua3Var5.h(i7), ua3Var5.h(i7));
                c5.setOnClickListener(new xm8(an8Var3, ua3Var5, ewbVar2, (byte) 1));
            }
            if (!en8Var.f) {
                if (!fn8Var.g1) {
                    npb S1 = kq7.w1(fn8Var.g2).S1();
                    TL_stories.StoryItem storyItem9 = en8Var.a;
                    int i8 = S1.a;
                    if (storyItem9 != null) {
                        if (storyItem9.dialogId != mfe.h(i8).e()) {
                            if (storyItem9.dialogId > 0) {
                                TLRPC.User b22 = kq7.w1(i8).b2(Long.valueOf(storyItem9.dialogId));
                                if (b22 != null) {
                                    if (b22.bot) {
                                    }
                                }
                            }
                            if (storyItem9.dialogId < 0) {
                                TLRPC.Chat O02 = kq7.w1(i8).O0(Long.valueOf(-storyItem9.dialogId));
                                if (O02 != null) {
                                    if (!O02.creator) {
                                        boolean z8 = storyItem9.out;
                                        if (z8) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = O02.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z8) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = O02.admin_rights;
                                            if (tL_chatAdminRights2 != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList = null;
                actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, qo6.M0(2131751521, null), false, ua3Var5);
                int i9 = ord.k7;
                c6.i(0.12f, i9);
                c6.d(ua3Var5.h(i9), ua3Var5.h(i9));
                b2 = 1;
                c6.setOnClickListener(new vm8(an8Var3, b2));
                r22 = (en8Var != null || (storyItem5 = en8Var.a) == null || (messageMedia = storyItem5.media) == null || (!vh7.h3(messageMedia.document) && ((photo = en8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b2;
                if (en8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    arrayList2 = new ArrayList();
                    TL_stories.StoryItem storyItem10 = en8Var.a;
                    if (storyItem10 != null && storyItem10.media_areas != null) {
                        for (int i10 = 0; i10 < en8Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = en8Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = pn.e(fn8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (m12 = vh7.m1(e)) != null && !hashSet2.contains(Long.valueOf(m12.id))) {
                                        hashSet2.add(Long.valueOf(m12.id));
                                        arrayList2.add(m12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem11 = en8Var.a;
                    if (storyItem11 == null || (arrayList3 = storyItem11.entities) == null || arrayList3.isEmpty()) {
                        mpb mpbVar = en8Var.b;
                        if (mpbVar != null && (urbVar = mpbVar.c) != null) {
                            if (urbVar.T0 != null) {
                                for (int i11 = 0; i11 < en8Var.b.c.T0.size(); i11++) {
                                    qje qjeVar = (qje) en8Var.b.c.T0.get(i11);
                                    if (qjeVar.a == 4 && (mediaArea = qjeVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = pn.e(fn8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (m1 = vh7.m1(e2)) != null && !hashSet2.contains(Long.valueOf(m1.id))) {
                                                hashSet2.add(Long.valueOf(m1.id));
                                                arrayList2.add(m1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = en8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (aoVarArr = (ao[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ao.class)) != null) {
                                int i12 = 0;
                                while (i12 < aoVarArr.length) {
                                    ao aoVar = aoVarArr[i12];
                                    TLRPC.Document document = aoVar.document;
                                    if (document == null) {
                                        num2 = num3;
                                        document = pn.e(fn8Var.g2, aoVar.documentId);
                                    } else {
                                        num2 = num3;
                                    }
                                    if (document != null) {
                                        TLRPC.InputStickerSet m13 = vh7.m1(document);
                                        if (!hashSet2.contains(Long.valueOf(m13.id))) {
                                            hashSet2.add(Long.valueOf(m13.id));
                                            arrayList2.add(m13);
                                        }
                                    }
                                    i12++;
                                    num3 = num2;
                                }
                            }
                        }
                    } else {
                        for (int i13 = 0; i13 < en8Var.a.entities.size(); i13++) {
                            TLRPC.MessageEntity messageEntity = en8Var.a.entities.get(i13);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = pn.e(fn8Var.g2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet m14 = vh7.m1(document2);
                                    if (!hashSet2.contains(Long.valueOf(m14.id))) {
                                        hashSet2.add(Long.valueOf(m14.id));
                                        arrayList2.add(m14);
                                    }
                                }
                            }
                        }
                    }
                    num = num3;
                } else {
                    num = num3;
                    arrayList2 = arrayList;
                }
                byte b7 = (arrayList2 != null || arrayList2.isEmpty()) ? (byte) 0 : b2;
                if (r22 == 0 || b7 != 0) {
                    l8 l8Var3 = new l8(ord.B8, ua3Var5, context);
                    l8Var3.setTag(R.id.fit_width_tag, num);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, tzg.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = en8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    mrb mrbVar = new mrb(an8Var3.r, fn8Var.g2, tLObject, en8Var.a, r22, arrayList2, ua3Var5);
                    mrbVar.setOnClickListener(new j46(an8Var3, mrbVar, (byte) 22));
                    mrbVar.setTag(R.id.fit_width_tag, num);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(mrbVar, tzg.o(-1, -2));
                }
                return;
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = c58.p(fn8Var.f1, 0L, false);
            boolean l0 = NotificationsCustomSettingsActivity.l0(fn8Var.g2, fn8Var.f1);
            long j2 = fn8Var.f1;
            int i14 = fn8Var.g2;
            if (j2 > 0) {
                ?? b23 = kq7.w1(i14).b2(Long.valueOf(fn8Var.f1));
                chat = b23;
                O0 = null;
                user = b23;
            } else {
                O0 = kq7.w1(i14).O0(Long.valueOf(-fn8Var.f1));
                chat = O0;
                user = null;
            }
            String trim = user == null ? O0 == null ? "" : O0.title : zfe.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (zfe.C(fn8Var.f1) || fn8Var.u0()) {
                b3 = 5;
                ua3Var6 = ua3Var9;
                an8Var4 = this;
            } else {
                if (l0) {
                    chat2 = O0;
                    j = 0;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, qo6.M0(2131747428, null), false, ua3Var9);
                    final byte b8 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: ym8
                        public final /* synthetic */ an8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b9 = b8;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            ua3 ua3Var13 = ua3Var9;
                            String str7 = p;
                            an8 an8Var7 = this.b;
                            switch (b9) {
                                case 0:
                                    fn8 fn8Var2 = an8Var7.x;
                                    kq7.w1(fn8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    c58.n(fn8Var2.g2).c0(fn8Var2.f1, 0L, true);
                                    q51 V = new x51(fn8Var2.G0, ua3Var13).V(Arrays.asList(tLObject2), an.X2(qo6.a0("NotificationsStoryMutedHint", null, 2131747427, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    an8 an8Var8 = fn8Var2.X0;
                                    if (an8Var8 != null) {
                                        an8Var8.a();
                                        break;
                                    }
                                    break;
                                default:
                                    fn8 fn8Var3 = an8Var7.x;
                                    kq7.w1(fn8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    c58.n(fn8Var3.g2).c0(fn8Var3.f1, 0L, true);
                                    q51 V2 = new x51(fn8Var3.G0, ua3Var13).V(Arrays.asList(tLObject2), an.X2(qo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    an8 an8Var9 = fn8Var3.X0;
                                    if (an8Var9 != null) {
                                        an8Var9.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ua3Var6 = ua3Var9;
                    c7.setOnClickListener(onClickListener);
                    c7.setMultiline(false);
                } else {
                    chat2 = O0;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, qo6.M0(2131747425, null), false, ua3Var9);
                    final byte b9 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: ym8
                        public final /* synthetic */ an8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b92 = b9;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            ua3 ua3Var13 = ua3Var9;
                            String str7 = p;
                            an8 an8Var7 = this.b;
                            switch (b92) {
                                case 0:
                                    fn8 fn8Var2 = an8Var7.x;
                                    kq7.w1(fn8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    c58.n(fn8Var2.g2).c0(fn8Var2.f1, 0L, true);
                                    q51 V = new x51(fn8Var2.G0, ua3Var13).V(Arrays.asList(tLObject2), an.X2(qo6.a0("NotificationsStoryMutedHint", null, 2131747427, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    an8 an8Var8 = fn8Var2.X0;
                                    if (an8Var8 != null) {
                                        an8Var8.a();
                                        break;
                                    }
                                    break;
                                default:
                                    fn8 fn8Var3 = an8Var7.x;
                                    kq7.w1(fn8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    c58.n(fn8Var3.g2).c0(fn8Var3.f1, 0L, true);
                                    q51 V2 = new x51(fn8Var3.G0, ua3Var13).V(Arrays.asList(tLObject2), an.X2(qo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    an8 an8Var9 = fn8Var3.X0;
                                    if (an8Var9 != null) {
                                        an8Var9.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ua3Var6 = ua3Var9;
                    c8.setOnClickListener(onClickListener2);
                    c8.setMultiline(false);
                }
                q57.e0(fn8Var.g2).Q0(true);
                boolean z9 = (user2 == null || user2.contact || !q57.e0(fn8Var.g2).J(fn8Var.f1)) ? z : true;
                if (fn8Var.f1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || yg2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z9) {
                    an8Var4 = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, qo6.M0(2131744201, null), false, ua3Var6).setOnClickListener(new vm8(an8Var4, (byte) 3));
                } else {
                    an8Var4 = this;
                    if (z2) {
                        if (z3) {
                            b3 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, qo6.M0(2131743363, null), false, ua3Var6).setOnClickListener(new vm8(an8Var4, b3));
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, qo6.M0(2131754106, null), false, ua3Var6).setOnClickListener(new vm8(an8Var4, (byte) 4));
                        }
                    }
                }
                b3 = 5;
            }
            if (en8Var.f) {
                ua3Var7 = ua3Var6;
                final byte b10 = 1;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, qo6.M0(2131746786, null), false, ua3Var6).setOnClickListener(new View.OnClickListener(an8Var4) { // from class: wm8
                    public final /* synthetic */ an8 b;

                    {
                        this.b = an8Var4;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b72 = b10;
                        ewb ewbVar5 = ewbVar3;
                        an8 an8Var7 = this.b;
                        switch (b72) {
                            case 0:
                                an8 an8Var8 = an8Var7.x.X0;
                                if (an8Var8 != null) {
                                    an8Var8.a();
                                }
                                ewbVar5.S();
                                break;
                            default:
                                an8 an8Var9 = an8Var7.x.X0;
                                if (an8Var9 != null) {
                                    an8Var9.a();
                                }
                                ewbVar5.S();
                                break;
                        }
                    }
                });
            } else {
                ua3Var7 = ua3Var6;
            }
            if (kq7.w1(fn8Var.g2).T3() || !en8Var.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z10 = kq7.w1(fn8Var.g2).W3;
                int i15 = 2131743959;
                if (mfe.h(fn8Var.g2).p()) {
                    if (z10) {
                        i5 = R.drawable.menu_quality_sd;
                        i15 = 2131743962;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M03 = qo6.M0(i15, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M03, false, ua3Var8).setOnClickListener(new x6(b3, fn8Var, z10));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = fn8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(gr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    ul8 ul8Var = new ul8(fn8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = an.M(24.0f);
                    int M2 = an.M(24.0f);
                    ul8Var.e = M;
                    ul8Var.f = M2;
                    int M3 = an.M(1.0f);
                    int i16 = -an.M(2.0f);
                    ul8Var.s = M3;
                    ul8Var.w = i16;
                    c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, qo6.M0(2131743959, null), false, ua3Var8);
                    c9.setOnClickListener(new nl8(fn8Var, (byte) 11));
                    c9.setIcon(ul8Var);
                }
            }
            if (fn8Var.G2 || !fn8Var.w2 || en8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                ua3Var5 = ua3Var7;
            } else {
                if (mfe.h(fn8Var.g2).p()) {
                    ua3Var5 = ua3Var7;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, qo6.M0(2131745491, null), false, ua3Var5).setOnClickListener(new vm8(an8Var4, (byte) 6));
                } else {
                    ua3Var5 = ua3Var7;
                    if (!kq7.w1(fn8Var.g2).T3()) {
                        Drawable drawable2 = context.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(gr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        ul8 ul8Var2 = new ul8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        c8 c10 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, qo6.M0(2131745491, null), false, ua3Var5);
                        c10.setIcon(ul8Var2);
                        c10.setOnClickListener(new l75(an8Var4, c10, ewbVar3, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!kq7.w1(fn8Var.g2).T3() && !fn8Var.h1) {
                fn8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (fn8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, qo6.M0(2131751685, null), false, ua3Var5).setOnClickListener(new vm8(an8Var4, (byte) 7));
            }
            if (fn8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, qo6.M0(2131752925, null), false, ua3Var5).setOnClickListener(new vm8(an8Var4, (byte) 8));
            }
            TL_stories.StoryItem storyItem12 = en8Var.a;
            if (storyItem12 != null) {
                if (storyItem12.translated && TextUtils.equals(storyItem12.translatedLng, a8e.D0())) {
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, qo6.M0(2131748946, null), false, ua3Var5).setOnClickListener(new vm8(an8Var4, (byte) 9));
                } else {
                    l9e l9eVar = kq7.w1(fn8Var.g2).o4;
                    TL_stories.StoryItem storyItem13 = en8Var.a;
                    l9eVar.getClass();
                    if (storyItem13 != null && !TextUtils.isEmpty(storyItem13.caption) && !p24.d(storyItem13.caption) && ((storyItem13.detectedLng == null && storyItem13.translatedText != null && TextUtils.equals(storyItem13.translatedLng, a8e.D0())) || ((str4 = storyItem13.detectedLng) != null && !l9eVar.x(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, qo6.M0(2131743405, null), false, ua3Var5).setOnClickListener(new vm8(an8Var4, (byte) 10));
                        an8Var4.t(actionBarPopupWindow$ActionBarPopupWindowLayout8, en8Var.a);
                        if (!fn8Var.G2 && !zfe.C(fn8Var.f1) && !fn8Var.u0()) {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, qo6.M0(2131745792, null), false, ua3Var5).setOnClickListener(new xm8(an8Var4, ewbVar3, ua3Var5));
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        an8Var3 = an8Var4;
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            an8Var4.t(actionBarPopupWindow$ActionBarPopupWindowLayout8, en8Var.a);
            if (!fn8Var.G2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, qo6.M0(2131745792, null), false, ua3Var5).setOnClickListener(new xm8(an8Var4, ewbVar3, ua3Var5));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            an8Var3 = an8Var4;
        }
        b2 = 1;
        arrayList = null;
        if (en8Var != null) {
        }
        if (en8Var == null) {
        }
        if (arrayList2 != null) {
        }
        if (r22 == 0) {
        }
        l8 l8Var32 = new l8(ord.B8, ua3Var5, context);
        l8Var32.setTag(R.id.fit_width_tag, num);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var32, tzg.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = en8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        mrb mrbVar2 = new mrb(an8Var3.r, fn8Var.g2, tLObject, en8Var.a, r22, arrayList2, ua3Var5);
        mrbVar2.setOnClickListener(new j46(an8Var3, mrbVar2, (byte) 22));
        mrbVar2.setTag(R.id.fit_width_tag, num);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(mrbVar2, tzg.o(-1, -2));
    }

    @Override // i9
    public final void k() {
        if (!this.c && !this.w[0]) {
            an.h3(new rm8(this, (byte) 3));
        }
        fn8 fn8Var = this.x;
        fn8Var.X0 = null;
        fn8Var.W0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        en8 en8Var;
        boolean z2 = this.f;
        fn8 fn8Var = this.x;
        if (!z2 || ((en8Var = fn8Var.s1) != null && en8Var.b != null)) {
            fn8Var.g3 = null;
            fn8Var.h3 = null;
            return;
        }
        Context context = fn8Var.getContext();
        d09 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final us4 us4Var = new us4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 19);
        ta7 ta7Var = new ta7((byte) 26);
        c8[] c8VarArr = new c8[5];
        ta7Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        ta7Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, qo6.M0(2131753710, null), false, null);
        c.setOnClickListener(new p90(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 9);
        b6Var.setMinimumWidth(an.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (qo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = an.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        ta7Var.c = x7Var;
        x7Var.setMinimumWidth(an.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new hc2(us4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, tzg.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 10);
        b6Var2.setMinimumWidth(an.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (qo6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = an.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, qo6.M0(2131744716, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: ml2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                us4 us4Var2 = us4Var;
                switch (b3) {
                    case 0:
                        us4Var2.Z(true, true, 0.2f);
                        break;
                    case 1:
                        us4Var2.Z(true, true, 0.5f);
                        break;
                    case 2:
                        us4Var2.Z(true, true, 1.0f);
                        break;
                    case 3:
                        us4Var2.Z(true, true, 1.5f);
                        break;
                    default:
                        us4Var2.Z(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, qo6.M0(2131744719, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: ml2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                us4 us4Var2 = us4Var;
                switch (b32) {
                    case 0:
                        us4Var2.Z(true, true, 0.2f);
                        break;
                    case 1:
                        us4Var2.Z(true, true, 0.5f);
                        break;
                    case 2:
                        us4Var2.Z(true, true, 1.0f);
                        break;
                    case 3:
                        us4Var2.Z(true, true, 1.5f);
                        break;
                    default:
                        us4Var2.Z(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, qo6.M0(2131744720, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: ml2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                us4 us4Var2 = us4Var;
                switch (b32) {
                    case 0:
                        us4Var2.Z(true, true, 0.2f);
                        break;
                    case 1:
                        us4Var2.Z(true, true, 0.5f);
                        break;
                    case 2:
                        us4Var2.Z(true, true, 1.0f);
                        break;
                    case 3:
                        us4Var2.Z(true, true, 1.5f);
                        break;
                    default:
                        us4Var2.Z(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, qo6.M0(2131744723, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: ml2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                us4 us4Var2 = us4Var;
                switch (b32) {
                    case 0:
                        us4Var2.Z(true, true, 0.2f);
                        break;
                    case 1:
                        us4Var2.Z(true, true, 0.5f);
                        break;
                    case 2:
                        us4Var2.Z(true, true, 1.0f);
                        break;
                    case 3:
                        us4Var2.Z(true, true, 1.5f);
                        break;
                    default:
                        us4Var2.Z(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, qo6.M0(2131744717, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: ml2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                us4 us4Var2 = us4Var;
                switch (b32) {
                    case 0:
                        us4Var2.Z(true, true, 0.2f);
                        break;
                    case 1:
                        us4Var2.Z(true, true, 0.5f);
                        break;
                    case 2:
                        us4Var2.Z(true, true, 1.0f);
                        break;
                    case 3:
                        us4Var2.Z(true, true, 1.5f);
                        break;
                    default:
                        us4Var2.Z(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        fn8Var.g3 = ta7Var;
        ta7Var.I0(true, ewb.E1);
        Context context2 = fn8Var.getContext();
        ua3 ua3Var = this.d;
        c8 c8Var = new c8(0, ua3Var, context2, false, false);
        fn8Var.h3 = c8Var;
        c8Var.k(qo6.M0(2131744724, null), R.drawable.msg_speed, null);
        fn8Var.a1(true);
        fn8Var.h3.setMinimumWidth(an.M(196.0f));
        fn8Var.h3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(fn8Var.h3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) fn8Var.h3.getLayoutParams();
        if (qo6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = an.M(48.0f);
        fn8Var.h3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) fn8Var.g3.b);
        c8 c8Var2 = fn8Var.h3;
        c8Var2.T = new um8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new vm8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(ord.B8, ua3Var, fn8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, tzg.o(-1, 8));
        }
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat O0;
        fn8 fn8Var = this.x;
        if (!fn8Var.h1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (O0 = kq7.w1(fn8Var.g2).O0(Long.valueOf(-fn8Var.f1))) == null) {
            return;
        }
        TLRPC.ChatFull P0 = kq7.w1(fn8Var.g2).P0(O0.id);
        if (P0 == null) {
            P0 = at7.b0(fn8Var.g2).I0(O0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (P0 == null || !P0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, qo6.M0(2131742988, null), false, this.d).setOnClickListener(new wh((Object) this, (Object) storyItem, (Object) this.e, (Object) O0, (byte) 14));
    }
}
