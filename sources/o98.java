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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o98 extends f9 {
    public boolean c;
    public final /* synthetic */ j63 d;
    public final /* synthetic */ jgb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ r98 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ t98 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o98(t98 t98Var, Context context, j63 j63Var, j63 j63Var2, jgb jgbVar, boolean z, boolean z2, boolean z3, Context context2, r98 r98Var, boolean[] zArr) {
        super(context, j63Var, true);
        this.x = t98Var;
        this.d = j63Var2;
        this.e = jgbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = r98Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x0148, code lost:
    
        if (r1.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0134, code lost:
    
        if (r8.stories_hidden != false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x014a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x08fc, code lost:
    
        if (r2.bot_can_edit != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0927, code lost:
    
        if (r2.delete_stories != false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0931, code lost:
    
        if (r0.delete_stories != false) goto L342;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0b38  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0aff  */
    /* JADX WARN: Type inference failed for: r1v145, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v4 */
    @Override // f9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        TL_stories.StoryItem storyItem;
        j63 j63Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        s98 s98Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        j63 j63Var2;
        j63 j63Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final o98 o98Var;
        j63 j63Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        j63 j63Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        ArrayList arrayList;
        byte b;
        fc6 fc6Var;
        TLRPC.GroupCall groupCall;
        fc6 fc6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r22;
        j63 j63Var6;
        Context context;
        ArrayList arrayList2;
        TLObject tLObject;
        zbb zbbVar;
        hm[] hmVarArr;
        j63 j63Var7;
        Context context2;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet i1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        TLRPC.InputStickerSet i12;
        TL_stories.StoryItem storyItem3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat M03;
        TLRPC.Chat chat;
        TLRPC.User user;
        byte b2;
        j63 j63Var8;
        j63 j63Var9;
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
        t98 t98Var = this.x;
        j63 j63Var10 = t98Var.r0;
        s98 s98Var2 = t98Var.E1;
        boolean z4 = this.h;
        Context context3 = this.r;
        final jgb jgbVar = this.e;
        final j63 j63Var11 = this.d;
        if (z4 || s98Var2.b != null) {
            TL_stories.StoryItem storyItem4 = s98Var2.a;
            if (s98Var2.b != null) {
                storyItem = storyItem4;
                j63Var = j63Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, xd6.M0(2131752562, null), false, j63Var11).setOnClickListener(new j98(this, (byte) 0));
            } else {
                storyItem = storyItem4;
                j63Var = j63Var11;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(t98Var.s1 || t98Var.I1.g(t98Var.r1)) || s98Var2.f || (storyItem2 = s98Var2.a) == null) {
                s98Var = s98Var2;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                jw5 jw5Var = new jw5(actionBarPopupWindow$ActionBarPopupWindowLayout2, j63Var);
                jw5Var.b(R.drawable.ic_ab_back, xd6.M0(2131753741, null), new qw2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                jw5Var.k();
                s98Var = s98Var2;
                o9b A = t98Var.getStoriesController().A(t98Var.r1, true);
                o9b A2 = t98Var.I1.A(t98Var.r1, false);
                boolean z5 = A2 != null && A2.a();
                j63 j63Var12 = j63Var;
                j63Var = j63Var12;
                jw5.e(jw5Var, A, hashSet, z5, new h98(this, j63Var, storyItem2), new ku0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) j63Var12, (byte) 15));
                int b3 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(jw5Var.G);
                a8 a8Var = new a8(0, j63Var, t98Var.getContext(), false, false);
                t98Var.u3 = a8Var;
                a8Var.j(xd6.M0(2131744454, null), R.drawable.menu_album_add, null);
                a8 a8Var2 = t98Var.u3;
                a8Var2.Q = new i98(actionBarPopupWindow$ActionBarPopupWindowLayout2, b3, (byte) 1);
                a8Var2.setOnClickListener(new j98(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(t98Var.u3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                j8 j8Var = new j8(xrb.H8, j63Var, t98Var.getContext());
                j8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(j8Var, rwe.o(-1, 8));
            }
            byte b4 = 13;
            if (t98Var.s1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i6 = t98Var.s2;
                sdb sdbVar = isEmpty ? new sdb(3, i6, new ArrayList()) : new sdb(i6, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                j63Var2 = j63Var;
                a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, xd6.M0(2131742428, null), false, j63Var2);
                c.setSubtext(sdbVar.toString());
                c.setOnClickListener(new dy4(this, sdbVar, storyItem, b4));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                j63Var2 = j63Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (t98Var.s1 || this.f) {
                j8 j8Var2 = new j8(xrb.H8, j63Var2, t98Var.getContext());
                j8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(j8Var2, rwe.o(-1, 8));
            }
            if (!t98Var.S2 && !s98Var.f && ((t98Var.A0() || ef7.s1(t98Var.s2).k5()) && this.n)) {
                a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, xd6.M0(t98Var.A0() ? 2131751245 : 2131751177, null), false, j63Var2);
                t98Var.i1 = c2;
                j63 j63Var13 = j63Var2;
                j63Var2 = j63Var13;
                c2.setOnClickListener(new nh(this, j63Var13, this.r, jgbVar, this.s, (byte) 12));
                if (t98Var.I1.L(t98Var.r1) && s98Var.e && !qia.b()) {
                    t98Var.i1.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem5 = s98Var.a;
            if (storyItem5 == null || !s98Var.e || s98Var.f || !(storyItem5.pinned || t98Var.B0())) {
                j63Var3 = j63Var2;
            } else {
                j63Var3 = j63Var2;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, xd6.M0(2131744320, null), false, j63Var2).setOnClickListener(new nh(this, this.r, storyItem, jgbVar, this.s, (byte) 13));
            }
            if ((t98Var.s1 || (t98Var.t1 && ef7.s1(t98Var.s2).O1().g(storyItem.dialogId))) && !s98Var.f) {
                boolean z6 = storyItem.pinned;
                boolean z7 = !z6;
                if (t98Var.s1) {
                    if (z6) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745629;
                        str = null;
                    }
                    M0 = xd6.M0(i, str);
                } else {
                    M0 = xd6.M0(!z6 ? 2131745630 : 2131746031, null);
                }
                j63 j63Var14 = j63Var3;
                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, j63Var14);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                q73 q73Var = new q73(this, storyItem, z7, j63Var14, (byte) 4);
                o98Var = this;
                j63Var4 = j63Var14;
                c3.setOnClickListener(q73Var);
            } else {
                o98Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                j63Var4 = j63Var3;
            }
            o98Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (t98Var.S2 || s98Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                j63Var5 = j63Var4;
            } else {
                if (s98Var.e) {
                    i3 = 2131745628;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745659;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                j63Var5 = j63Var4;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, xd6.M0(i3, str3), false, j63Var5).setOnClickListener(new j98(o98Var, (byte) 11));
            }
            if (!ef7.s1(t98Var.s2).M3() && !s98Var.f && !t98Var.t1) {
                t98Var.s0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (t98Var.t1 && t98Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, xd6.M0(2131751719, null), false, j63Var5).setOnClickListener(new j98(o98Var, (byte) 12));
            }
            if (t98Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, xd6.M0(2131752955, null), false, j63Var5).setOnClickListener(new j98(o98Var, b4));
            }
            TL_stories.StoryItem storyItem6 = s98Var.a;
            if (storyItem6 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem6.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (fc6Var2 = fc6.N) != null && fc6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    fc6 fc6Var3 = fc6.N;
                    boolean z8 = fc6Var3 != null && fc6Var3.r();
                    if (z8) {
                        str2 = null;
                        M02 = xd6.M0(2131743496, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = xd6.M0(2131748060, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, j63Var5).setOnClickListener(new v6((byte) 6, o98Var, z8));
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, xd6.M0(2131754747, str2), false, j63Var5).setOnClickListener(new j98(o98Var, (byte) 14));
                }
            }
            if (s98Var.f) {
                final byte b5 = 0;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, xd6.M0(2131746941, null), false, j63Var5).setOnClickListener(new View.OnClickListener(o98Var) { // from class: k98
                    public final /* synthetic */ o98 b;

                    {
                        this.b = o98Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b6 = b5;
                        jgb jgbVar2 = jgbVar;
                        o98 o98Var2 = this.b;
                        switch (b6) {
                            case 0:
                                o98 o98Var3 = o98Var2.x.j1;
                                if (o98Var3 != null) {
                                    o98Var3.a();
                                }
                                jgbVar2.S();
                                break;
                            default:
                                o98 o98Var4 = o98Var2.x.j1;
                                if (o98Var4 != null) {
                                    o98Var4.a();
                                }
                                jgbVar2.S();
                                break;
                        }
                    }
                });
            }
            if (s98Var.f && (t98Var.r1 == wec.h(t98Var.s2).e() || gd2.w(14, ef7.s1(t98Var.s2).M0(Long.valueOf(-t98Var.r1))) || ((fc6Var = jgbVar.B0) != null && s98Var.i(fc6Var.j()) && (groupCall = jgbVar.B0.s) != null && groupCall.creator))) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, xd6.M0(2131748536, null), false, j63Var5).setOnClickListener(new l98(o98Var, j63Var5, jgbVar, (byte) 0));
            }
            if (s98Var.f) {
                a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, xd6.M0(2131748566, null), false, j63Var5);
                int i7 = xrb.q7;
                c4.h(0.12f, i7);
                c4.d(j63Var5.h(i7), j63Var5.h(i7));
                c4.setOnClickListener(new l98(o98Var, j63Var5, jgbVar, (byte) 1));
            }
            if (!s98Var.f) {
                if (!t98Var.s1) {
                    z9b O1 = ef7.s1(t98Var.s2).O1();
                    TL_stories.StoryItem storyItem7 = s98Var.a;
                    int i8 = O1.a;
                    if (storyItem7 != null) {
                        if (storyItem7.dialogId != wec.h(i8).e()) {
                            if (storyItem7.dialogId > 0) {
                                TLRPC.User X1 = ef7.s1(i8).X1(Long.valueOf(storyItem7.dialogId));
                                if (X1 != null) {
                                    if (X1.bot) {
                                    }
                                }
                            }
                            if (storyItem7.dialogId < 0) {
                                TLRPC.Chat M04 = ef7.s1(i8).M0(Long.valueOf(-storyItem7.dialogId));
                                if (M04 != null) {
                                    if (!M04.creator) {
                                        boolean z9 = storyItem7.out;
                                        if (z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = M04.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = M04.admin_rights;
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
                a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, xd6.M0(2131751555, null), false, j63Var5);
                int i9 = xrb.q7;
                c5.h(0.12f, i9);
                c5.d(j63Var5.h(i9), j63Var5.h(i9));
                b = 1;
                c5.setOnClickListener(new j98(o98Var, b));
                r22 = (s98Var != null || (storyItem3 = s98Var.a) == null || (messageMedia = storyItem3.media) == null || (!a77.V2(messageMedia.document) && ((photo = s98Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (s98Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem8 = s98Var.a;
                    if (storyItem8 != null && storyItem8.media_areas != null) {
                        for (int i10 = 0; i10 < s98Var.a.media_areas.size(); i10++) {
                            TL_stories.MediaArea mediaArea2 = s98Var.a.media_areas.get(i10);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = wl.e(t98Var.s2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (i12 = a77.i1(e)) != null && !hashSet2.contains(Long.valueOf(i12.id))) {
                                        hashSet2.add(Long.valueOf(i12.id));
                                        arrayList4.add(i12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem9 = s98Var.a;
                    if (storyItem9 == null || (arrayList3 = storyItem9.entities) == null || arrayList3.isEmpty()) {
                        y9b y9bVar = s98Var.b;
                        if (y9bVar != null && (zbbVar = y9bVar.c) != null) {
                            if (zbbVar.T0 != null) {
                                for (int i11 = 0; i11 < s98Var.b.c.T0.size(); i11++) {
                                    lic licVar = (lic) s98Var.b.c.T0.get(i11);
                                    if (licVar.a == 4 && (mediaArea = licVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = wl.e(t98Var.s2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (i1 = a77.i1(e2)) != null && !hashSet2.contains(Long.valueOf(i1.id))) {
                                                hashSet2.add(Long.valueOf(i1.id));
                                                arrayList4.add(i1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = s98Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (hmVarArr = (hm[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), hm.class)) != null) {
                                int i13 = 0;
                                while (i13 < hmVarArr.length) {
                                    hm hmVar = hmVarArr[i13];
                                    TLRPC.Document document = hmVar.document;
                                    if (document == null) {
                                        j63Var7 = j63Var5;
                                        document = wl.e(t98Var.s2, hmVar.documentId);
                                    } else {
                                        j63Var7 = j63Var5;
                                    }
                                    if (document == null) {
                                        context2 = context3;
                                    } else {
                                        TLRPC.InputStickerSet i14 = a77.i1(document);
                                        context2 = context3;
                                        if (!hashSet2.contains(Long.valueOf(i14.id))) {
                                            hashSet2.add(Long.valueOf(i14.id));
                                            arrayList4.add(i14);
                                        }
                                    }
                                    i13++;
                                    context3 = context2;
                                    j63Var5 = j63Var7;
                                }
                            }
                        }
                    } else {
                        for (int i15 = 0; i15 < s98Var.a.entities.size(); i15++) {
                            TLRPC.MessageEntity messageEntity = s98Var.a.entities.get(i15);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = wl.e(t98Var.s2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet i16 = a77.i1(document2);
                                    if (!hashSet2.contains(Long.valueOf(i16.id))) {
                                        hashSet2.add(Long.valueOf(i16.id));
                                        arrayList4.add(i16);
                                    }
                                }
                            }
                        }
                    }
                    j63Var6 = j63Var5;
                    context = context3;
                    arrayList2 = arrayList4;
                } else {
                    j63Var6 = j63Var5;
                    context = context3;
                    arrayList2 = arrayList;
                }
                boolean z10 = arrayList2 == null && !arrayList2.isEmpty();
                if (r22 == 0 || z10) {
                    j63 j63Var15 = j63Var6;
                    j8 j8Var3 = new j8(xrb.H8, j63Var15, context);
                    j8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var3, rwe.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = s98Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    rbb rbbVar = new rbb(o98Var.r, t98Var.s2, tLObject, s98Var.a, r22, arrayList2, j63Var15);
                    rbbVar.setOnClickListener(new yx5(o98Var, rbbVar, (byte) 19));
                    rbbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(rbbVar, rwe.o(-1, -2));
                }
                return;
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = ls7.p(t98Var.r1, 0L, false);
            boolean c0 = NotificationsCustomSettingsActivity.c0(t98Var.s2, t98Var.r1);
            long j2 = t98Var.r1;
            int i17 = t98Var.s2;
            if (j2 > 0) {
                ?? X12 = ef7.s1(i17).X1(Long.valueOf(t98Var.r1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = ef7.s1(i17).M0(Long.valueOf(-t98Var.r1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : jfc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str5 = trim;
            if (jfc.C(t98Var.r1) || t98Var.A0()) {
                b2 = 5;
                j63Var8 = j63Var11;
                o98Var = this;
            } else {
                if (c0) {
                    chat2 = M03;
                    j = 0;
                    a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, xd6.M0(2131747582, null), false, j63Var11);
                    final byte b6 = 0;
                    user2 = user;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: m98
                        public final /* synthetic */ o98 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b7 = b6;
                            String str6 = str5;
                            TLObject tLObject2 = chat3;
                            j63 j63Var16 = j63Var11;
                            String str7 = p;
                            o98 o98Var2 = this.b;
                            switch (b7) {
                                case 0:
                                    t98 t98Var2 = o98Var2.x;
                                    ef7.s1(t98Var2.s2).X3.edit().putBoolean("stories_" + str7, false).apply();
                                    ls7.n(t98Var2.s2).c0(t98Var2.r1, 0L, true);
                                    w21 V = new e31(t98Var2.S0, j63Var16).V(Arrays.asList(tLObject2), hl.T2(xd6.a0("NotificationsStoryMutedHint", null, 2131747581, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    o98 o98Var3 = t98Var2.j1;
                                    if (o98Var3 != null) {
                                        o98Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    t98 t98Var3 = o98Var2.x;
                                    ef7.s1(t98Var3.s2).X3.edit().putBoolean("stories_" + str7, true).apply();
                                    ls7.n(t98Var3.s2).c0(t98Var3.r1, 0L, true);
                                    w21 V2 = new e31(t98Var3.S0, j63Var16).V(Arrays.asList(tLObject2), hl.T2(xd6.a0("NotificationsStoryUnmutedHint", null, 2131747578, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    o98 o98Var4 = t98Var3.j1;
                                    if (o98Var4 != null) {
                                        o98Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    j63Var8 = j63Var11;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    chat2 = M03;
                    j = 0;
                    final TLRPC.Chat chat4 = chat;
                    z = false;
                    user2 = user;
                    a8 c7 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, xd6.M0(2131747579, null), false, j63Var11);
                    final byte b7 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: m98
                        public final /* synthetic */ o98 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b72 = b7;
                            String str6 = str5;
                            TLObject tLObject2 = chat4;
                            j63 j63Var16 = j63Var11;
                            String str7 = p;
                            o98 o98Var2 = this.b;
                            switch (b72) {
                                case 0:
                                    t98 t98Var2 = o98Var2.x;
                                    ef7.s1(t98Var2.s2).X3.edit().putBoolean("stories_" + str7, false).apply();
                                    ls7.n(t98Var2.s2).c0(t98Var2.r1, 0L, true);
                                    w21 V = new e31(t98Var2.S0, j63Var16).V(Arrays.asList(tLObject2), hl.T2(xd6.a0("NotificationsStoryMutedHint", null, 2131747581, str6)), null, null);
                                    V.a = 2;
                                    V.j();
                                    o98 o98Var3 = t98Var2.j1;
                                    if (o98Var3 != null) {
                                        o98Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    t98 t98Var3 = o98Var2.x;
                                    ef7.s1(t98Var3.s2).X3.edit().putBoolean("stories_" + str7, true).apply();
                                    ls7.n(t98Var3.s2).c0(t98Var3.r1, 0L, true);
                                    w21 V2 = new e31(t98Var3.S0, j63Var16).V(Arrays.asList(tLObject2), hl.T2(xd6.a0("NotificationsStoryUnmutedHint", null, 2131747578, str6)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    o98 o98Var4 = t98Var3.j1;
                                    if (o98Var4 != null) {
                                        o98Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    j63Var8 = j63Var11;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                qu6.d0(t98Var.s2).P0(true);
                boolean z11 = (user2 == null || user2.contact || !qu6.d0(t98Var.s2).I(t98Var.r1)) ? z : true;
                if (t98Var.r1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    TLRPC.Chat chat5 = chat2;
                    z2 = (chat5 == null || gd2.r0(chat5)) ? z : true;
                    if (chat5 != null) {
                    }
                    z3 = z;
                }
                if (z11) {
                    o98Var = this;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, xd6.M0(2131744397, null), false, j63Var8).setOnClickListener(new j98(o98Var, (byte) 3));
                } else {
                    o98Var = this;
                    if (z2) {
                        if (z3) {
                            b2 = 5;
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, xd6.M0(2131743561, null), false, j63Var8).setOnClickListener(new j98(o98Var, b2));
                        } else {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, xd6.M0(2131754138, null), false, j63Var8).setOnClickListener(new j98(o98Var, (byte) 4));
                        }
                    }
                }
                b2 = 5;
            }
            if (s98Var2.f) {
                j63Var9 = j63Var8;
                final byte b8 = 1;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, xd6.M0(2131746941, null), false, j63Var8).setOnClickListener(new View.OnClickListener(o98Var) { // from class: k98
                    public final /* synthetic */ o98 b;

                    {
                        this.b = o98Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b62 = b8;
                        jgb jgbVar2 = jgbVar;
                        o98 o98Var2 = this.b;
                        switch (b62) {
                            case 0:
                                o98 o98Var3 = o98Var2.x.j1;
                                if (o98Var3 != null) {
                                    o98Var3.a();
                                }
                                jgbVar2.S();
                                break;
                            default:
                                o98 o98Var4 = o98Var2.x.j1;
                                if (o98Var4 != null) {
                                    o98Var4.a();
                                }
                                jgbVar2.S();
                                break;
                        }
                    }
                });
            } else {
                j63Var9 = j63Var8;
            }
            if (ef7.s1(t98Var.s2).M3() || !s98Var2.e) {
                i4 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z12 = ef7.s1(t98Var.s2).R3;
                int i18 = 2131744155;
                if (wec.h(t98Var.s2).p()) {
                    if (z12) {
                        i5 = R.drawable.menu_quality_sd;
                        i18 = 2131744158;
                    } else {
                        i5 = R.drawable.menu_quality_hd;
                    }
                    String M05 = xd6.M0(i18, null);
                    i4 = R.drawable.msg_gallery_locked2;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, M05, false, j63Var10).setOnClickListener(new v6(b2, t98Var, z12));
                } else {
                    i4 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = t98Var.getContext().getDrawable(i4);
                    drawable.setColorFilter(new PorterDuffColorFilter(fn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    i88 i88Var = new i88(t98Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = hl.M(24.0f);
                    int M2 = hl.M(24.0f);
                    i88Var.e = M;
                    i88Var.f = M2;
                    int M3 = hl.M(1.0f);
                    int i19 = -hl.M(2.0f);
                    i88Var.s = M3;
                    i88Var.w = i19;
                    a8 c8 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, xd6.M0(2131744155, null), false, j63Var10);
                    c8.setOnClickListener(new b88(t98Var, (byte) 11));
                    c8.setIcon(i88Var);
                }
            }
            if (t98Var.S2 || !t98Var.I2 || s98Var2.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                j63Var5 = j63Var9;
            } else {
                if (wec.h(t98Var.s2).p()) {
                    j63Var5 = j63Var9;
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, xd6.M0(2131745649, null), false, j63Var5).setOnClickListener(new j98(o98Var, (byte) 6));
                } else {
                    j63Var5 = j63Var9;
                    if (!ef7.s1(t98Var.s2).M3()) {
                        Drawable drawable2 = context3.getDrawable(i4);
                        drawable2.setColorFilter(new PorterDuffColorFilter(fn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        i88 i88Var2 = new i88(context3.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        a8 c9 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, xd6.M0(2131745649, null), false, j63Var5);
                        c9.setIcon(i88Var2);
                        c9.setOnClickListener(new dy4(o98Var, c9, jgbVar, (byte) 14));
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (!ef7.s1(t98Var.s2).M3() && !t98Var.t1) {
                t98Var.s0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (t98Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, xd6.M0(2131751719, null), false, j63Var5).setOnClickListener(new j98(o98Var, (byte) 7));
            }
            if (t98Var.K2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, xd6.M0(2131752955, null), false, j63Var5).setOnClickListener(new j98(o98Var, (byte) 8));
            }
            TL_stories.StoryItem storyItem10 = s98Var2.a;
            if (storyItem10 != null) {
                if (storyItem10.translated && TextUtils.equals(storyItem10.translatedLng, p7c.H0())) {
                    r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, xd6.M0(2131749050, null), false, j63Var5).setOnClickListener(new j98(o98Var, (byte) 9));
                } else {
                    y8c y8cVar = ef7.s1(t98Var.s2).j4;
                    TL_stories.StoryItem storyItem11 = s98Var2.a;
                    y8cVar.getClass();
                    if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !bw3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, p7c.H0())) || ((str4 = storyItem11.detectedLng) != null && !y8cVar.v(str4)))) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, xd6.M0(2131743603, null), false, j63Var5).setOnClickListener(new j98(o98Var, (byte) 10));
                        o98Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, s98Var2.a);
                        if (!t98Var.S2 && !jfc.C(t98Var.r1) && !t98Var.A0()) {
                            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, xd6.M0(2131745949, null), false, j63Var5).setOnClickListener(new l98(o98Var, jgbVar, j63Var5));
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        s98Var = s98Var2;
                    }
                }
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            o98Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, s98Var2.a);
            if (!t98Var.S2) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, xd6.M0(2131745949, null), false, j63Var5).setOnClickListener(new l98(o98Var, jgbVar, j63Var5));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            s98Var = s98Var2;
        }
        b = 1;
        arrayList = null;
        if (s98Var != null) {
        }
        if (s98Var == null) {
        }
        if (arrayList2 == null) {
        }
        if (r22 == 0) {
        }
        j63 j63Var152 = j63Var6;
        j8 j8Var32 = new j8(xrb.H8, j63Var152, context);
        j8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(j8Var32, rwe.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = s98Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        rbb rbbVar2 = new rbb(o98Var.r, t98Var.s2, tLObject, s98Var.a, r22, arrayList2, j63Var152);
        rbbVar2.setOnClickListener(new yx5(o98Var, rbbVar2, (byte) 19));
        rbbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(rbbVar2, rwe.o(-1, -2));
    }

    @Override // f9
    public final void k() {
        if (!this.c && !this.w[0]) {
            hl.d3(new e98(this, (byte) 3));
        }
        t98 t98Var = this.x;
        t98Var.j1 = null;
        t98Var.i1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        s98 s98Var;
        boolean z2 = this.f;
        t98 t98Var = this.x;
        if (!z2 || ((s98Var = t98Var.E1) != null && s98Var.b != null)) {
            t98Var.s3 = null;
            t98Var.t3 = null;
            return;
        }
        Context context = t98Var.getContext();
        rm8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final wn4 wn4Var = new wn4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 18);
        wz6 wz6Var = new wz6((byte) 22);
        a8[] a8VarArr = new a8[5];
        wz6Var.d = a8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        wz6Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, xd6.M0(2131753741, null), false, null);
        c.setOnClickListener(new x60(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(hl.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (xd6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = hl.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        v7 v7Var = new v7(context, null);
        wz6Var.c = v7Var;
        v7Var.setMinimumWidth(hl.M(196.0f));
        v7Var.setDrawShadow(false);
        v7Var.setBackgroundColor(-14540254);
        v7Var.setTextColor(-1);
        v7Var.setOnValueChange(new u82(wn4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, rwe.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(hl.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (xd6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = hl.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, xd6.M0(2131744912, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: oh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                wn4 wn4Var2 = wn4Var;
                switch (b3) {
                    case 0:
                        wn4Var2.a0(true, true, 0.2f);
                        break;
                    case 1:
                        wn4Var2.a0(true, true, 0.5f);
                        break;
                    case 2:
                        wn4Var2.a0(true, true, 1.0f);
                        break;
                    case 3:
                        wn4Var2.a0(true, true, 1.5f);
                        break;
                    default:
                        wn4Var2.a0(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        a8VarArr[0] = c2;
        a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, xd6.M0(2131744915, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: oh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                wn4 wn4Var2 = wn4Var;
                switch (b32) {
                    case 0:
                        wn4Var2.a0(true, true, 0.2f);
                        break;
                    case 1:
                        wn4Var2.a0(true, true, 0.5f);
                        break;
                    case 2:
                        wn4Var2.a0(true, true, 1.0f);
                        break;
                    case 3:
                        wn4Var2.a0(true, true, 1.5f);
                        break;
                    default:
                        wn4Var2.a0(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        a8VarArr[1] = c3;
        a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, xd6.M0(2131744916, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: oh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                wn4 wn4Var2 = wn4Var;
                switch (b32) {
                    case 0:
                        wn4Var2.a0(true, true, 0.2f);
                        break;
                    case 1:
                        wn4Var2.a0(true, true, 0.5f);
                        break;
                    case 2:
                        wn4Var2.a0(true, true, 1.0f);
                        break;
                    case 3:
                        wn4Var2.a0(true, true, 1.5f);
                        break;
                    default:
                        wn4Var2.a0(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        a8VarArr[2] = c4;
        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, xd6.M0(2131744919, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: oh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                wn4 wn4Var2 = wn4Var;
                switch (b32) {
                    case 0:
                        wn4Var2.a0(true, true, 0.2f);
                        break;
                    case 1:
                        wn4Var2.a0(true, true, 0.5f);
                        break;
                    case 2:
                        wn4Var2.a0(true, true, 1.0f);
                        break;
                    case 3:
                        wn4Var2.a0(true, true, 1.5f);
                        break;
                    default:
                        wn4Var2.a0(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        a8VarArr[3] = c5;
        a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, xd6.M0(2131744913, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: oh2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                wn4 wn4Var2 = wn4Var;
                switch (b32) {
                    case 0:
                        wn4Var2.a0(true, true, 0.2f);
                        break;
                    case 1:
                        wn4Var2.a0(true, true, 0.5f);
                        break;
                    case 2:
                        wn4Var2.a0(true, true, 1.0f);
                        break;
                    case 3:
                        wn4Var2.a0(true, true, 1.5f);
                        break;
                    default:
                        wn4Var2.a0(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        a8VarArr[4] = c6;
        t98Var.s3 = wz6Var;
        wz6Var.A0(true, jgb.B1);
        Context context2 = t98Var.getContext();
        j63 j63Var = this.d;
        a8 a8Var = new a8(0, j63Var, context2, false, false);
        t98Var.t3 = a8Var;
        a8Var.j(xd6.M0(2131744920, null), R.drawable.msg_speed, null);
        t98Var.g1(true);
        t98Var.t3.setMinimumWidth(hl.M(196.0f));
        t98Var.t3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(t98Var.t3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) t98Var.t3.getLayoutParams();
        if (xd6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = hl.M(48.0f);
        t98Var.t3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) t98Var.s3.b);
        a8 a8Var2 = t98Var.t3;
        a8Var2.Q = new i98(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        a8Var2.setOnClickListener(new j98(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            j8 j8Var = new j8(xrb.H8, j63Var, t98Var.getContext());
            j8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, rwe.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        t98 t98Var = this.x;
        if (!t98Var.t1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = ef7.s1(t98Var.s2).M0(Long.valueOf(-t98Var.r1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = ef7.s1(t98Var.s2).N0(M0.id);
        if (N0 == null) {
            N0 = uh7.a0(t98Var.s2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, xd6.M0(2131743186, null), false, this.d).setOnClickListener(new cg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 13));
    }
}
