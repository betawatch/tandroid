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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class en8 extends i9 {
    public boolean c;
    public final /* synthetic */ cb3 d;
    public final /* synthetic */ lwb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ hn8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ jn8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en8(jn8 jn8Var, Context context, cb3 cb3Var, cb3 cb3Var2, lwb lwbVar, boolean z, boolean z2, boolean z3, Context context2, hn8 hn8Var, boolean[] zArr) {
        super(context, cb3Var, true);
        this.x = jn8Var;
        this.d = cb3Var2;
        this.e = lwbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = hn8Var;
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
        cb3 cb3Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        TL_stories.StoryItem storyItem3;
        byte b;
        en8 en8Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        cb3 cb3Var2;
        lwb lwbVar;
        en8 en8Var2;
        cb3 cb3Var3;
        final lwb lwbVar2;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        TL_stories.StoryItem storyItem4;
        final en8 en8Var3;
        cb3 cb3Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        cb3 cb3Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        ArrayList arrayList;
        byte b2;
        fn6 fn6Var;
        TLRPC.GroupCall groupCall;
        fn6 fn6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        Integer num;
        ArrayList arrayList2;
        TLObject tLObject;
        bsb bsbVar;
        co[] coVarArr;
        Integer num2;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet m1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        TLRPC.InputStickerSet m12;
        TL_stories.StoryItem storyItem5;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat N0;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b3;
        cb3 cb3Var6;
        final en8 en8Var4;
        cb3 cb3Var7;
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
        jn8 jn8Var = this.x;
        cb3 cb3Var8 = jn8Var.f0;
        in8 in8Var = jn8Var.s1;
        boolean z4 = this.h;
        Context context = this.r;
        final lwb lwbVar3 = this.e;
        final cb3 cb3Var9 = this.d;
        if (z4 || in8Var.b != null) {
            TL_stories.StoryItem storyItem6 = in8Var.a;
            if (in8Var.b != null) {
                storyItem = storyItem6;
                cb3Var = cb3Var9;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, xo6.M0(2131752532, null), false, cb3Var9).setOnClickListener(new zm8(this, (byte) 0));
            } else {
                storyItem = storyItem6;
                cb3Var = cb3Var9;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(jn8Var.g1 || jn8Var.w1.g(jn8Var.f1)) || in8Var.f || (storyItem2 = in8Var.a) == null) {
                en8Var = this;
                storyItem3 = storyItem;
                b = 12;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                g76 g76Var = new g76(actionBarPopupWindow$ActionBarPopupWindowLayout2, cb3Var);
                g76Var.b(R.drawable.ic_ab_back, xo6.M0(2131753710, null), new d13(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                g76Var.k();
                storyItem3 = storyItem;
                ipb A = jn8Var.getStoriesController().A(jn8Var.f1, true);
                ipb A2 = jn8Var.w1.A(jn8Var.f1, false);
                b = 12;
                cb3 cb3Var10 = cb3Var;
                cb3Var = cb3Var10;
                en8Var = this;
                g76.e(g76Var, A, hashSet, A2 != null && A2.a(), new r98((Object) this, (Object) cb3Var, (Object) storyItem2, (byte) 12), new gx0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) cb3Var10, (byte) 16));
                int b4 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(g76Var.I);
                c8 c8Var = new c8(0, cb3Var, jn8Var.getContext(), false, false);
                jn8Var.i3 = c8Var;
                c8Var.k(xo6.M0(2131744255, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = jn8Var.i3;
                c8Var2.T = new ym8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b4, (byte) 1);
                c8Var2.setOnClickListener(new zm8(en8Var, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(jn8Var.i3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(l8c.B8, cb3Var, jn8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, num3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, mgf.o(-1, 8));
            }
            byte b5 = 13;
            if (jn8Var.g1) {
                boolean isEmpty = storyItem3.privacy.isEmpty();
                int i6 = jn8Var.g2;
                utb utbVar = isEmpty ? new utb(3, i6, new ArrayList()) : new utb(i6, storyItem3.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                cb3Var2 = cb3Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, xo6.M0(2131742221, null), false, cb3Var2);
                c.setSubtext(utbVar.toString());
                c.setOnClickListener(new r75(en8Var, utbVar, storyItem3, b5));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                cb3Var2 = cb3Var;
            }
            en8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (jn8Var.g1 || en8Var.f) {
                l8 l8Var2 = new l8(l8c.B8, cb3Var2, jn8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, num3);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, mgf.o(-1, 8));
            }
            if (jn8Var.G2 || in8Var.f || !((jn8Var.u0() || pq7.v1(jn8Var.g2).p5()) && en8Var.n)) {
                lwbVar = lwbVar3;
                en8Var2 = en8Var;
            } else {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, xo6.M0(jn8Var.u0() ? 2131751211 : 2131751143, null), false, cb3Var2);
                jn8Var.W0 = c2;
                cb3 cb3Var11 = cb3Var2;
                en8 en8Var5 = en8Var;
                ij ijVar = new ij(en8Var5, cb3Var11, en8Var.r, lwbVar3, en8Var.s, (byte) 12);
                en8Var2 = en8Var5;
                cb3Var2 = cb3Var11;
                lwbVar = lwbVar3;
                c2.setOnClickListener(ijVar);
                if (jn8Var.w1.L(jn8Var.f1) && in8Var.e && !yxa.b()) {
                    jn8Var.W0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem7 = in8Var.a;
            if (storyItem7 == null || !in8Var.e || in8Var.f || !(storyItem7.pinned || jn8Var.v0())) {
                cb3Var3 = cb3Var2;
                lwbVar2 = lwbVar;
            } else {
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, xo6.M0(2131744121, null), false, cb3Var2);
                cb3Var3 = cb3Var2;
                Context context2 = en8Var2.r;
                hn8 hn8Var = en8Var2.s;
                en8 en8Var6 = en8Var2;
                lwb lwbVar4 = lwbVar;
                lwbVar2 = lwbVar4;
                c3.setOnClickListener(new ij(en8Var6, context2, storyItem3, lwbVar4, hn8Var, (byte) 13));
            }
            if ((jn8Var.g1 || (jn8Var.h1 && pq7.v1(jn8Var.g2).R1().g(storyItem3.dialogId))) && !in8Var.f) {
                boolean z5 = storyItem3.pinned;
                boolean z6 = !z5;
                if (jn8Var.g1) {
                    if (z5) {
                        str = null;
                        i = 2131754090;
                    } else {
                        i = 2131745468;
                        str = null;
                    }
                    M0 = xo6.M0(i, str);
                } else {
                    M0 = xo6.M0(!z5 ? 2131745469 : 2131745873, null);
                }
                cb3 cb3Var12 = cb3Var3;
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z5 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, cb3Var12);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                storyItem4 = storyItem3;
                en8Var3 = this;
                cb3Var4 = cb3Var12;
                c4.setOnClickListener(new jc3(this, storyItem4, z6, cb3Var12, (byte) 5));
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                storyItem4 = storyItem3;
                cb3Var4 = cb3Var3;
                en8Var3 = this;
            }
            en8Var3.t(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem4);
            if (jn8Var.G2 || in8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                cb3Var5 = cb3Var4;
            } else {
                if (in8Var.e) {
                    i3 = 2131745467;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745498;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                cb3Var5 = cb3Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, xo6.M0(i3, str3), false, cb3Var5).setOnClickListener(new zm8(en8Var3, (byte) 11));
            }
            if (!pq7.v1(jn8Var.g2).R3() && !in8Var.f && !jn8Var.h1) {
                jn8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (jn8Var.h1 && jn8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, xo6.M0(2131751685, null), false, cb3Var5).setOnClickListener(new zm8(en8Var3, b));
            }
            if (jn8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, xo6.M0(2131752925, null), false, cb3Var5).setOnClickListener(new zm8(en8Var3, b5));
            }
            TL_stories.StoryItem storyItem8 = in8Var.a;
            if (storyItem8 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem8.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (fn6Var2 = fn6.Q) != null && fn6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    fn6 fn6Var3 = fn6.Q;
                    boolean z7 = fn6Var3 != null && fn6Var3.r();
                    if (z7) {
                        str2 = null;
                        M02 = xo6.M0(2131743295, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = xo6.M0(2131747945, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, cb3Var5).setOnClickListener(new x6((byte) 6, en8Var3, z7));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, xo6.M0(2131754747, str2), false, cb3Var5).setOnClickListener(new zm8(en8Var3, (byte) 14));
                }
            }
            if (in8Var.f) {
                final byte b6 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, xo6.M0(2131746783, null), false, cb3Var5).setOnClickListener(new View.OnClickListener(en8Var3) { // from class: an8
                    public final /* synthetic */ en8 b;

                    {
                        this.b = en8Var3;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b6;
                        lwb lwbVar5 = lwbVar2;
                        en8 en8Var7 = this.b;
                        switch (b7) {
                            case 0:
                                en8 en8Var8 = en8Var7.x.X0;
                                if (en8Var8 != null) {
                                    en8Var8.a();
                                }
                                lwbVar5.S();
                                break;
                            default:
                                en8 en8Var9 = en8Var7.x.X0;
                                if (en8Var9 != null) {
                                    en8Var9.a();
                                }
                                lwbVar5.S();
                                break;
                        }
                    }
                });
            }
            if (in8Var.f && (jn8Var.f1 == hwc.h(jn8Var.g2).e() || hh2.w(14, pq7.v1(jn8Var.g2).N0(Long.valueOf(-jn8Var.f1))) || ((fn6Var = lwbVar2.E0) != null && in8Var.i(fn6Var.j()) && (groupCall = lwbVar2.E0.s) != null && groupCall.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, xo6.M0(2131748426, null), false, cb3Var5).setOnClickListener(new bn8(en8Var3, cb3Var5, lwbVar2, (byte) 0));
            }
            if (in8Var.f) {
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, xo6.M0(2131748456, null), false, cb3Var5);
                int i7 = l8c.k7;
                c5.i(0.12f, i7);
                c5.d(cb3Var5.h(i7), cb3Var5.h(i7));
                c5.setOnClickListener(new bn8(en8Var3, cb3Var5, lwbVar2, (byte) 1));
            }
            if (!in8Var.f) {
                if (!jn8Var.g1) {
                    upb R1 = pq7.v1(jn8Var.g2).R1();
                    TL_stories.StoryItem storyItem9 = in8Var.a;
                    int i8 = R1.a;
                    if (storyItem9 != null) {
                        if (storyItem9.dialogId != hwc.h(i8).e()) {
                            if (storyItem9.dialogId > 0) {
                                TLRPC.User a2 = pq7.v1(i8).a2(Long.valueOf(storyItem9.dialogId));
                                if (a2 != null) {
                                    if (a2.bot) {
                                    }
                                }
                            }
                            if (storyItem9.dialogId < 0) {
                                TLRPC.Chat N02 = pq7.v1(i8).N0(Long.valueOf(-storyItem9.dialogId));
                                if (N02 != null) {
                                    if (!N02.creator) {
                                        boolean z8 = storyItem9.out;
                                        if (z8) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = N02.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z8) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = N02.admin_rights;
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
                c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, xo6.M0(2131751521, null), false, cb3Var5);
                int i9 = l8c.k7;
                c6.i(0.12f, i9);
                c6.d(cb3Var5.h(i9), cb3Var5.h(i9));
                b2 = 1;
                c6.setOnClickListener(new zm8(en8Var3, b2));
                r22 = (in8Var != null || (storyItem5 = in8Var.a) == null || (messageMedia = storyItem5.media) == null || (!fi7.h3(messageMedia.document) && ((photo = in8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b2;
                if (in8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    arrayList2 = new ArrayList();
                    TL_stories.StoryItem storyItem10 = in8Var.a;
                    if (storyItem10 != null && storyItem10.media_areas != null) {
                        for (int i10 = 0; i10 < in8Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = in8Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = rn.e(jn8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (m12 = fi7.m1(e)) != null && !hashSet2.contains(Long.valueOf(m12.id))) {
                                        hashSet2.add(Long.valueOf(m12.id));
                                        arrayList2.add(m12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem11 = in8Var.a;
                    if (storyItem11 == null || (arrayList3 = storyItem11.entities) == null || arrayList3.isEmpty()) {
                        tpb tpbVar = in8Var.b;
                        if (tpbVar != null && (bsbVar = tpbVar.c) != null) {
                            if (bsbVar.T0 != null) {
                                for (int i11 = 0; i11 < in8Var.b.c.T0.size(); i11++) {
                                    l0d l0dVar = (l0d) in8Var.b.c.T0.get(i11);
                                    if (l0dVar.a == 4 && (mediaArea = l0dVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = rn.e(jn8Var.g2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (m1 = fi7.m1(e2)) != null && !hashSet2.contains(Long.valueOf(m1.id))) {
                                                hashSet2.add(Long.valueOf(m1.id));
                                                arrayList2.add(m1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = in8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (coVarArr = (co[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), co.class)) != null) {
                                int i12 = 0;
                                while (i12 < coVarArr.length) {
                                    co coVar = coVarArr[i12];
                                    TLRPC.Document document = coVar.document;
                                    if (document == null) {
                                        num2 = num3;
                                        document = rn.e(jn8Var.g2, coVar.documentId);
                                    } else {
                                        num2 = num3;
                                    }
                                    if (document != null) {
                                        TLRPC.InputStickerSet m13 = fi7.m1(document);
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
                        for (int i13 = 0; i13 < in8Var.a.entities.size(); i13++) {
                            TLRPC.MessageEntity messageEntity = in8Var.a.entities.get(i13);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = rn.e(jn8Var.g2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet m14 = fi7.m1(document2);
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
                    l8 l8Var3 = new l8(l8c.B8, cb3Var5, context);
                    l8Var3.setTag(R.id.fit_width_tag, num);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, mgf.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = in8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    trb trbVar = new trb(en8Var3.r, jn8Var.g2, tLObject, in8Var.a, r22, arrayList2, cb3Var5);
                    trbVar.setOnClickListener(new r46(en8Var3, trbVar, (byte) 22));
                    trbVar.setTag(R.id.fit_width_tag, num);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(trbVar, mgf.o(-1, -2));
                }
                return;
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        } else {
            s(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = h58.p(jn8Var.f1, 0L, false);
            boolean k0 = NotificationsCustomSettingsActivity.k0(jn8Var.g2, jn8Var.f1);
            long j2 = jn8Var.f1;
            int i14 = jn8Var.g2;
            if (j2 > 0) {
                ?? a22 = pq7.v1(i14).a2(Long.valueOf(jn8Var.f1));
                chat = a22;
                N0 = null;
                user = a22;
            } else {
                N0 = pq7.v1(i14).N0(Long.valueOf(-jn8Var.f1));
                chat = N0;
                user = null;
            }
            String trim = user == null ? N0 == null ? "" : N0.title : uwc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (uwc.C(jn8Var.f1) || jn8Var.u0()) {
                b3 = 5;
                cb3Var6 = cb3Var9;
                en8Var4 = this;
            } else {
                if (k0) {
                    chat2 = N0;
                    j = 0;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, xo6.M0(2131747425, null), false, cb3Var9);
                    final byte b8 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: cn8
                        public final /* synthetic */ en8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b9 = b8;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            cb3 cb3Var13 = cb3Var9;
                            String str7 = p;
                            en8 en8Var7 = this.b;
                            switch (b9) {
                                case 0:
                                    jn8 jn8Var2 = en8Var7.x;
                                    pq7.v1(jn8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    h58.n(jn8Var2.g2).c0(jn8Var2.f1, 0L, true);
                                    w51 V = new d61(jn8Var2.G0, cb3Var13).V(Arrays.asList(tLObject2), cn.W2(xo6.a0("NotificationsStoryMutedHint", null, 2131747424, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    en8 en8Var8 = jn8Var2.X0;
                                    if (en8Var8 != null) {
                                        en8Var8.a();
                                        break;
                                    }
                                    break;
                                default:
                                    jn8 jn8Var3 = en8Var7.x;
                                    pq7.v1(jn8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    h58.n(jn8Var3.g2).c0(jn8Var3.f1, 0L, true);
                                    w51 V2 = new d61(jn8Var3.G0, cb3Var13).V(Arrays.asList(tLObject2), cn.W2(xo6.a0("NotificationsStoryUnmutedHint", null, 2131747421, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    en8 en8Var9 = jn8Var3.X0;
                                    if (en8Var9 != null) {
                                        en8Var9.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    cb3Var6 = cb3Var9;
                    c7.setOnClickListener(onClickListener);
                    c7.setMultiline(false);
                } else {
                    chat2 = N0;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, xo6.M0(2131747422, null), false, cb3Var9);
                    final byte b9 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: cn8
                        public final /* synthetic */ en8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b92 = b9;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            cb3 cb3Var13 = cb3Var9;
                            String str7 = p;
                            en8 en8Var7 = this.b;
                            switch (b92) {
                                case 0:
                                    jn8 jn8Var2 = en8Var7.x;
                                    pq7.v1(jn8Var2.g2).c4.edit().putBoolean("stories_" + str7, false).apply();
                                    h58.n(jn8Var2.g2).c0(jn8Var2.f1, 0L, true);
                                    w51 V = new d61(jn8Var2.G0, cb3Var13).V(Arrays.asList(tLObject2), cn.W2(xo6.a0("NotificationsStoryMutedHint", null, 2131747424, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    en8 en8Var8 = jn8Var2.X0;
                                    if (en8Var8 != null) {
                                        en8Var8.a();
                                        break;
                                    }
                                    break;
                                default:
                                    jn8 jn8Var3 = en8Var7.x;
                                    pq7.v1(jn8Var3.g2).c4.edit().putBoolean("stories_" + str7, true).apply();
                                    h58.n(jn8Var3.g2).c0(jn8Var3.f1, 0L, true);
                                    w51 V2 = new d61(jn8Var3.G0, cb3Var13).V(Arrays.asList(tLObject2), cn.W2(xo6.a0("NotificationsStoryUnmutedHint", null, 2131747421, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    en8 en8Var9 = jn8Var3.X0;
                                    if (en8Var9 != null) {
                                        en8Var9.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    cb3Var6 = cb3Var9;
                    c8.setOnClickListener(onClickListener2);
                    c8.setMultiline(false);
                }
                x57.e0(jn8Var.g2).Q0(true);
                boolean z9 = (user2 == null || user2.contact || !x57.e0(jn8Var.g2).J(jn8Var.f1)) ? z : true;
                if (jn8Var.f1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || hh2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z9) {
                    en8Var4 = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, xo6.M0(2131744198, null), false, cb3Var6).setOnClickListener(new zm8(en8Var4, (byte) 3));
                } else {
                    en8Var4 = this;
                    if (z2) {
                        if (z3) {
                            b3 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, xo6.M0(2131743360, null), false, cb3Var6).setOnClickListener(new zm8(en8Var4, b3));
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, xo6.M0(2131754106, null), false, cb3Var6).setOnClickListener(new zm8(en8Var4, (byte) 4));
                        }
                    }
                }
                b3 = 5;
            }
            if (in8Var.f) {
                cb3Var7 = cb3Var6;
                final byte b10 = 1;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, xo6.M0(2131746783, null), false, cb3Var6).setOnClickListener(new View.OnClickListener(en8Var4) { // from class: an8
                    public final /* synthetic */ en8 b;

                    {
                        this.b = en8Var4;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b72 = b10;
                        lwb lwbVar5 = lwbVar3;
                        en8 en8Var7 = this.b;
                        switch (b72) {
                            case 0:
                                en8 en8Var8 = en8Var7.x.X0;
                                if (en8Var8 != null) {
                                    en8Var8.a();
                                }
                                lwbVar5.S();
                                break;
                            default:
                                en8 en8Var9 = en8Var7.x.X0;
                                if (en8Var9 != null) {
                                    en8Var9.a();
                                }
                                lwbVar5.S();
                                break;
                        }
                    }
                });
            } else {
                cb3Var7 = cb3Var6;
            }
            if (pq7.v1(jn8Var.g2).R3() || !in8Var.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z10 = pq7.v1(jn8Var.g2).W3;
                int i15 = 2131743956;
                if (hwc.h(jn8Var.g2).p()) {
                    if (z10) {
                        i5 = R.drawable.menu_quality_sd;
                        i15 = 2131743959;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M03 = xo6.M0(i15, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M03, false, cb3Var8).setOnClickListener(new x6(b3, jn8Var, z10));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = jn8Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(or2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    zl8 zl8Var = new zl8(jn8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = cn.M(24.0f);
                    int M2 = cn.M(24.0f);
                    zl8Var.e = M;
                    zl8Var.f = M2;
                    int M3 = cn.M(1.0f);
                    int i16 = -cn.M(2.0f);
                    zl8Var.s = M3;
                    zl8Var.w = i16;
                    c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, xo6.M0(2131743956, null), false, cb3Var8);
                    c9.setOnClickListener(new sl8(jn8Var, (byte) 11));
                    c9.setIcon(zl8Var);
                }
            }
            if (jn8Var.G2 || !jn8Var.w2 || in8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                cb3Var5 = cb3Var7;
            } else {
                if (hwc.h(jn8Var.g2).p()) {
                    cb3Var5 = cb3Var7;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, xo6.M0(2131745488, null), false, cb3Var5).setOnClickListener(new zm8(en8Var4, (byte) 6));
                } else {
                    cb3Var5 = cb3Var7;
                    if (!pq7.v1(jn8Var.g2).R3()) {
                        Drawable drawable2 = context.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(or2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        zl8 zl8Var2 = new zl8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        c8 c10 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, xo6.M0(2131745488, null), false, cb3Var5);
                        c10.setIcon(zl8Var2);
                        c10.setOnClickListener(new r75(en8Var4, c10, lwbVar3, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!pq7.v1(jn8Var.g2).R3() && !jn8Var.h1) {
                jn8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (jn8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, xo6.M0(2131751685, null), false, cb3Var5).setOnClickListener(new zm8(en8Var4, (byte) 7));
            }
            if (jn8Var.y2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, xo6.M0(2131752925, null), false, cb3Var5).setOnClickListener(new zm8(en8Var4, (byte) 8));
            }
            TL_stories.StoryItem storyItem12 = in8Var.a;
            if (storyItem12 != null) {
                if (storyItem12.translated && TextUtils.equals(storyItem12.translatedLng, voc.D0())) {
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, xo6.M0(2131748943, null), false, cb3Var5).setOnClickListener(new zm8(en8Var4, (byte) 9));
                } else {
                    hqc hqcVar = pq7.v1(jn8Var.g2).o4;
                    TL_stories.StoryItem storyItem13 = in8Var.a;
                    hqcVar.getClass();
                    if (storyItem13 != null && !TextUtils.isEmpty(storyItem13.caption) && !u24.d(storyItem13.caption) && ((storyItem13.detectedLng == null && storyItem13.translatedText != null && TextUtils.equals(storyItem13.translatedLng, voc.D0())) || ((str4 = storyItem13.detectedLng) != null && !hqcVar.w(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, xo6.M0(2131743402, null), false, cb3Var5).setOnClickListener(new zm8(en8Var4, (byte) 10));
                        en8Var4.t(actionBarPopupWindow$ActionBarPopupWindowLayout8, in8Var.a);
                        if (!jn8Var.G2 && !uwc.C(jn8Var.f1) && !jn8Var.u0()) {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, xo6.M0(2131745789, null), false, cb3Var5).setOnClickListener(new bn8(en8Var4, lwbVar3, cb3Var5));
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        en8Var3 = en8Var4;
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            en8Var4.t(actionBarPopupWindow$ActionBarPopupWindowLayout8, in8Var.a);
            if (!jn8Var.G2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, xo6.M0(2131745789, null), false, cb3Var5).setOnClickListener(new bn8(en8Var4, lwbVar3, cb3Var5));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            en8Var3 = en8Var4;
        }
        b2 = 1;
        arrayList = null;
        if (in8Var != null) {
        }
        if (in8Var == null) {
        }
        if (arrayList2 != null) {
        }
        if (r22 == 0) {
        }
        l8 l8Var32 = new l8(l8c.B8, cb3Var5, context);
        l8Var32.setTag(R.id.fit_width_tag, num);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var32, mgf.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = in8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        trb trbVar2 = new trb(en8Var3.r, jn8Var.g2, tLObject, in8Var.a, r22, arrayList2, cb3Var5);
        trbVar2.setOnClickListener(new r46(en8Var3, trbVar2, (byte) 22));
        trbVar2.setTag(R.id.fit_width_tag, num);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(trbVar2, mgf.o(-1, -2));
    }

    @Override // i9
    public final void k() {
        if (!this.c && !this.w[0]) {
            cn.g3(new vm8(this, (byte) 3));
        }
        jn8 jn8Var = this.x;
        jn8Var.X0 = null;
        jn8Var.W0 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        in8 in8Var;
        boolean z2 = this.f;
        jn8 jn8Var = this.x;
        if (!z2 || ((in8Var = jn8Var.s1) != null && in8Var.b != null)) {
            jn8Var.g3 = null;
            jn8Var.h3 = null;
            return;
        }
        Context context = jn8Var.getContext();
        h09 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final ct4 ct4Var = new ct4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 19);
        bb7 bb7Var = new bb7((byte) 26);
        c8[] c8VarArr = new c8[5];
        bb7Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        bb7Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, xo6.M0(2131753710, null), false, null);
        c.setOnClickListener(new r90(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(cn.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (xo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cn.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        bb7Var.c = x7Var;
        x7Var.setMinimumWidth(cn.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new pc2(ct4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, mgf.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(cn.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (xo6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = cn.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, xo6.M0(2131744713, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: vl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ct4 ct4Var2 = ct4Var;
                switch (b3) {
                    case 0:
                        ct4Var2.j0(true, true, 0.2f);
                        break;
                    case 1:
                        ct4Var2.j0(true, true, 0.5f);
                        break;
                    case 2:
                        ct4Var2.j0(true, true, 1.0f);
                        break;
                    case 3:
                        ct4Var2.j0(true, true, 1.5f);
                        break;
                    default:
                        ct4Var2.j0(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, xo6.M0(2131744716, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: vl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ct4 ct4Var2 = ct4Var;
                switch (b32) {
                    case 0:
                        ct4Var2.j0(true, true, 0.2f);
                        break;
                    case 1:
                        ct4Var2.j0(true, true, 0.5f);
                        break;
                    case 2:
                        ct4Var2.j0(true, true, 1.0f);
                        break;
                    case 3:
                        ct4Var2.j0(true, true, 1.5f);
                        break;
                    default:
                        ct4Var2.j0(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, xo6.M0(2131744717, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: vl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                ct4 ct4Var2 = ct4Var;
                switch (b32) {
                    case 0:
                        ct4Var2.j0(true, true, 0.2f);
                        break;
                    case 1:
                        ct4Var2.j0(true, true, 0.5f);
                        break;
                    case 2:
                        ct4Var2.j0(true, true, 1.0f);
                        break;
                    case 3:
                        ct4Var2.j0(true, true, 1.5f);
                        break;
                    default:
                        ct4Var2.j0(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, xo6.M0(2131744720, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: vl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                ct4 ct4Var2 = ct4Var;
                switch (b32) {
                    case 0:
                        ct4Var2.j0(true, true, 0.2f);
                        break;
                    case 1:
                        ct4Var2.j0(true, true, 0.5f);
                        break;
                    case 2:
                        ct4Var2.j0(true, true, 1.0f);
                        break;
                    case 3:
                        ct4Var2.j0(true, true, 1.5f);
                        break;
                    default:
                        ct4Var2.j0(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, xo6.M0(2131744714, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: vl2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                ct4 ct4Var2 = ct4Var;
                switch (b32) {
                    case 0:
                        ct4Var2.j0(true, true, 0.2f);
                        break;
                    case 1:
                        ct4Var2.j0(true, true, 0.5f);
                        break;
                    case 2:
                        ct4Var2.j0(true, true, 1.0f);
                        break;
                    case 3:
                        ct4Var2.j0(true, true, 1.5f);
                        break;
                    default:
                        ct4Var2.j0(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        jn8Var.g3 = bb7Var;
        bb7Var.G0(true, lwb.E1);
        Context context2 = jn8Var.getContext();
        cb3 cb3Var = this.d;
        c8 c8Var = new c8(0, cb3Var, context2, false, false);
        jn8Var.h3 = c8Var;
        c8Var.k(xo6.M0(2131744721, null), R.drawable.msg_speed, null);
        jn8Var.a1(true);
        jn8Var.h3.setMinimumWidth(cn.M(196.0f));
        jn8Var.h3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(jn8Var.h3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) jn8Var.h3.getLayoutParams();
        if (xo6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = cn.M(48.0f);
        jn8Var.h3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) jn8Var.g3.b);
        c8 c8Var2 = jn8Var.h3;
        c8Var2.T = new ym8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new zm8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(l8c.B8, cb3Var, jn8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, mgf.o(-1, 8));
        }
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat N0;
        jn8 jn8Var = this.x;
        if (!jn8Var.h1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (N0 = pq7.v1(jn8Var.g2).N0(Long.valueOf(-jn8Var.f1))) == null) {
            return;
        }
        TLRPC.ChatFull O0 = pq7.v1(jn8Var.g2).O0(N0.id);
        if (O0 == null) {
            O0 = et7.a0(jn8Var.g2).H0(N0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (O0 == null || !O0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, xo6.M0(2131742985, null), false, this.d).setOnClickListener(new xh((Object) this, (Object) storyItem, (Object) this.e, (Object) N0, (byte) 14));
    }
}
