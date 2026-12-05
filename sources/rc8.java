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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rc8 extends g9 {
    public boolean c;
    public final /* synthetic */ w73 d;
    public final /* synthetic */ ujb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ uc8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ wc8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc8(wc8 wc8Var, Context context, w73 w73Var, w73 w73Var2, ujb ujbVar, boolean z, boolean z2, boolean z3, Context context2, uc8 uc8Var, boolean[] zArr) {
        super(context, w73Var, true);
        this.x = wc8Var;
        this.d = w73Var2;
        this.e = ujbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = uc8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:260:0x0155, code lost:
    
        if (r14.stories_hidden != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0143, code lost:
    
        if (r8.stories_hidden != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0157, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x091f, code lost:
    
        if (r2.bot_can_edit != false) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x094a, code lost:
    
        if (r2.delete_stories != false) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0954, code lost:
    
        if (r0.delete_stories != false) goto L339;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0b46  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x042e  */
    /* JADX WARN: Type inference failed for: r1v199, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v4 */
    @Override // g9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        Context context;
        TL_stories.StoryItem storyItem;
        w73 w73Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        w73 w73Var2;
        w73 w73Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final rc8 rc8Var;
        w73 w73Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        w73 w73Var5;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        byte b;
        ie6 ie6Var;
        TLRPC.GroupCall groupCall;
        ie6 ie6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r24;
        ArrayList arrayList2;
        TLObject tLObject;
        lfb lfbVar;
        pm[] pmVarArr;
        int i4;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet j1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        TLRPC.InputStickerSet j12;
        TL_stories.StoryItem storyItem3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat M03;
        TLRPC.Chat chat;
        TLRPC.User user;
        String str4;
        ujb ujbVar;
        w73 w73Var6;
        final ujb ujbVar2;
        int i5;
        int i6;
        int i7;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        TL_stories.StoryItem storyItem4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str5;
        int i8;
        TLRPC.User user2;
        long j;
        TLRPC.Chat chat2;
        boolean z;
        boolean z2;
        boolean z3;
        wc8 wc8Var = this.x;
        w73 w73Var7 = wc8Var.v0;
        vc8 vc8Var = wc8Var.I1;
        boolean z4 = this.h;
        Context context2 = this.r;
        final ujb ujbVar3 = this.e;
        w73 w73Var8 = this.d;
        if (z4 || vc8Var.b != null) {
            context = context2;
            TL_stories.StoryItem storyItem5 = vc8Var.a;
            if (vc8Var.b != null) {
                storyItem = storyItem5;
                w73Var = w73Var8;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, ag6.M0(2131752562, null), false, w73Var8).setOnClickListener(new mc8(this, (byte) 0));
            } else {
                storyItem = storyItem5;
                w73Var = w73Var8;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if ((wc8Var.w1 || wc8Var.M1.g(wc8Var.v1)) && !vc8Var.f && (storyItem2 = vc8Var.a) != null) {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                ny5 ny5Var = new ny5(actionBarPopupWindow$ActionBarPopupWindowLayout2, w73Var);
                ny5Var.b(R.drawable.ic_ab_back, ag6.M0(2131753741, null), new cy2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                ny5Var.k();
                bdb A = wc8Var.getStoriesController().A(wc8Var.v1, true);
                bdb A2 = wc8Var.M1.A(wc8Var.v1, false);
                w73 w73Var9 = w73Var;
                w73Var = w73Var9;
                ny5.e(ny5Var, A, hashSet, A2 != null && A2.a(), new bc8(this, w73Var, storyItem2, (byte) 2), new jv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) w73Var9, (byte) 16));
                int b2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(ny5Var.H);
                b8 b8Var = new b8(0, w73Var, wc8Var.getContext(), false, false);
                wc8Var.y3 = b8Var;
                b8Var.j(ag6.M0(2131744403, null), R.drawable.menu_album_add, null);
                b8 b8Var2 = wc8Var.y3;
                b8Var2.Q = new lc8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b2, (byte) 1);
                b8Var2.setOnClickListener(new mc8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(wc8Var.y3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                k8 k8Var = new k8(lvb.H8, w73Var, wc8Var.getContext());
                k8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(k8Var, j0f.o(-1, 8));
            }
            byte b3 = 13;
            if (wc8Var.w1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i9 = wc8Var.w2;
                dhb dhbVar = isEmpty ? new dhb(3, i9, new ArrayList()) : new dhb(i9, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                w73Var2 = w73Var;
                b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, ag6.M0(2131742377, null), false, w73Var2);
                c.setSubtext(dhbVar.toString());
                c.setOnClickListener(new d05(this, dhbVar, storyItem, b3));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                w73Var2 = w73Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (wc8Var.w1 || this.f) {
                k8 k8Var2 = new k8(lvb.H8, w73Var2, wc8Var.getContext());
                k8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(k8Var2, j0f.o(-1, 8));
            }
            if (!wc8Var.W2 && !vc8Var.f && ((wc8Var.C0() || kh7.s1(wc8Var.w2).l5()) && this.n)) {
                b8 c2 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, ag6.M0(wc8Var.C0() ? 2131751245 : 2131751177, null), false, w73Var2);
                wc8Var.m1 = c2;
                w73 w73Var10 = w73Var2;
                w73Var2 = w73Var10;
                c2.setOnClickListener(new vh(this, w73Var10, this.r, ujbVar3, this.s, (byte) 12));
                if (wc8Var.M1.L(wc8Var.v1) && vc8Var.e && !tla.b()) {
                    wc8Var.m1.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem6 = vc8Var.a;
            if (storyItem6 == null || !vc8Var.e || vc8Var.f || !(storyItem6.pinned || wc8Var.D0())) {
                w73Var3 = w73Var2;
            } else {
                w73Var3 = w73Var2;
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, ag6.M0(2131744269, null), false, w73Var2).setOnClickListener(new vh(this, this.r, storyItem, ujbVar3, this.s, (byte) 13));
            }
            if ((wc8Var.w1 || (wc8Var.x1 && kh7.s1(wc8Var.w2).O1().g(storyItem.dialogId))) && !vc8Var.f) {
                boolean z5 = storyItem.pinned;
                boolean z6 = !z5;
                if (wc8Var.w1) {
                    if (z5) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745581;
                        str = null;
                    }
                    M0 = ag6.M0(i, str);
                } else {
                    M0 = ag6.M0(!z5 ? 2131745582 : 2131745986, null);
                }
                w73 w73Var11 = w73Var3;
                b8 c3 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z5 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, w73Var11);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                d93 d93Var = new d93(this, storyItem, z6, w73Var11, (byte) 5);
                rc8Var = this;
                w73Var4 = w73Var11;
                c3.setOnClickListener(d93Var);
            } else {
                rc8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                w73Var4 = w73Var3;
            }
            rc8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (wc8Var.W2 || vc8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                w73Var5 = w73Var4;
            } else {
                if (vc8Var.e) {
                    i3 = 2131745580;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745611;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                w73Var5 = w73Var4;
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, ag6.M0(i3, str3), false, w73Var5).setOnClickListener(new mc8(rc8Var, (byte) 11));
            }
            if (!kh7.s1(wc8Var.w2).N3() && !vc8Var.f && !wc8Var.x1) {
                wc8Var.u0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (wc8Var.x1 && wc8Var.O2) {
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, ag6.M0(2131751719, null), false, w73Var5).setOnClickListener(new mc8(rc8Var, (byte) 12));
            }
            if (wc8Var.O2) {
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, ag6.M0(2131752955, null), false, w73Var5).setOnClickListener(new mc8(rc8Var, b3));
            }
            TL_stories.StoryItem storyItem7 = vc8Var.a;
            if (storyItem7 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem7.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (ie6Var2 = ie6.N) != null && ie6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    ie6 ie6Var3 = ie6.N;
                    boolean z7 = ie6Var3 != null && ie6Var3.r();
                    if (z7) {
                        str2 = null;
                        M02 = ag6.M0(2131743445, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = ag6.M0(2131748057, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, w73Var5).setOnClickListener(new w6((byte) 6, rc8Var, z7));
                    s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, ag6.M0(2131754747, str2), false, w73Var5).setOnClickListener(new mc8(rc8Var, (byte) 14));
                }
            }
            if (vc8Var.f) {
                final byte b4 = 0;
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, ag6.M0(2131746896, null), false, w73Var5).setOnClickListener(new View.OnClickListener(rc8Var) { // from class: nc8
                    public final /* synthetic */ rc8 b;

                    {
                        this.b = rc8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b5 = b4;
                        ujb ujbVar4 = ujbVar3;
                        rc8 rc8Var2 = this.b;
                        switch (b5) {
                            case 0:
                                rc8 rc8Var3 = rc8Var2.x.n1;
                                if (rc8Var3 != null) {
                                    rc8Var3.a();
                                }
                                ujbVar4.S();
                                break;
                            default:
                                rc8 rc8Var4 = rc8Var2.x.n1;
                                if (rc8Var4 != null) {
                                    rc8Var4.a();
                                }
                                ujbVar4.S();
                                break;
                        }
                    }
                });
            }
            if (vc8Var.f && (wc8Var.v1 == nic.h(wc8Var.w2).e() || ne2.w(14, kh7.s1(wc8Var.w2).M0(Long.valueOf(-wc8Var.v1))) || ((ie6Var = ujbVar3.B0) != null && vc8Var.i(ie6Var.j()) && (groupCall = ujbVar3.B0.s) != null && groupCall.creator))) {
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, ag6.M0(2131748533, null), false, w73Var5).setOnClickListener(new oc8(rc8Var, w73Var5, ujbVar3, (byte) 0));
            }
            if (vc8Var.f) {
                b8 c4 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, ag6.M0(2131748563, null), false, w73Var5);
                int i10 = lvb.q7;
                c4.h(0.12f, i10);
                c4.d(w73Var5.i(i10), w73Var5.i(i10));
                c4.setOnClickListener(new oc8(rc8Var, w73Var5, ujbVar3, (byte) 1));
            }
            if (!vc8Var.f) {
                if (!wc8Var.w1) {
                    mdb O1 = kh7.s1(wc8Var.w2).O1();
                    TL_stories.StoryItem storyItem8 = vc8Var.a;
                    int i11 = O1.a;
                    if (storyItem8 != null) {
                        if (storyItem8.dialogId != nic.h(i11).e()) {
                            if (storyItem8.dialogId > 0) {
                                TLRPC.User X1 = kh7.s1(i11).X1(Long.valueOf(storyItem8.dialogId));
                                if (X1 != null) {
                                    if (X1.bot) {
                                    }
                                }
                            }
                            if (storyItem8.dialogId < 0) {
                                TLRPC.Chat M04 = kh7.s1(i11).M0(Long.valueOf(-storyItem8.dialogId));
                                if (M04 != null) {
                                    if (!M04.creator) {
                                        boolean z8 = storyItem8.out;
                                        if (z8) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = M04.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z8) {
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
                b8 c5 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, ag6.M0(2131751555, null), false, w73Var5);
                int i12 = lvb.q7;
                c5.h(0.12f, i12);
                c5.d(w73Var5.i(i12), w73Var5.i(i12));
                b = 1;
                c5.setOnClickListener(new mc8(rc8Var, b));
                r24 = (vc8Var != null || (storyItem3 = vc8Var.a) == null || (messageMedia = storyItem3.media) == null || (!e97.W2(messageMedia.document) && ((photo = vc8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (vc8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem9 = vc8Var.a;
                    if (storyItem9 != null && storyItem9.media_areas != null) {
                        for (int i13 = 0; i13 < vc8Var.a.media_areas.size(); i13++) {
                            TL_stories.MediaArea mediaArea2 = vc8Var.a.media_areas.get(i13);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = em.e(wc8Var.w2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (j12 = e97.j1(e)) != null && !hashSet2.contains(Long.valueOf(j12.id))) {
                                        hashSet2.add(Long.valueOf(j12.id));
                                        arrayList4.add(j12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem10 = vc8Var.a;
                    if (storyItem10 == null || (arrayList3 = storyItem10.entities) == null || arrayList3.isEmpty()) {
                        ldb ldbVar = vc8Var.b;
                        if (ldbVar != null && (lfbVar = ldbVar.c) != null) {
                            if (lfbVar.T0 != null) {
                                for (int i14 = 0; i14 < vc8Var.b.c.T0.size(); i14++) {
                                    cmc cmcVar = (cmc) vc8Var.b.c.T0.get(i14);
                                    if (cmcVar.a == 4 && (mediaArea = cmcVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = em.e(wc8Var.w2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (j1 = e97.j1(e2)) != null && !hashSet2.contains(Long.valueOf(j1.id))) {
                                                hashSet2.add(Long.valueOf(j1.id));
                                                arrayList4.add(j1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = vc8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (pmVarArr = (pm[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), pm.class)) != null) {
                                int i15 = 0;
                                while (i15 < pmVarArr.length) {
                                    pm pmVar = pmVarArr[i15];
                                    TLRPC.Document document = pmVar.document;
                                    if (document == null) {
                                        i4 = i15;
                                        document = em.e(wc8Var.w2, pmVar.documentId);
                                    } else {
                                        i4 = i15;
                                    }
                                    if (document != null) {
                                        TLRPC.InputStickerSet j13 = e97.j1(document);
                                        if (!hashSet2.contains(Long.valueOf(j13.id))) {
                                            hashSet2.add(Long.valueOf(j13.id));
                                            arrayList4.add(j13);
                                        }
                                    }
                                    i15 = i4 + 1;
                                }
                            }
                        }
                    } else {
                        for (int i16 = 0; i16 < vc8Var.a.entities.size(); i16++) {
                            TLRPC.MessageEntity messageEntity = vc8Var.a.entities.get(i16);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = em.e(wc8Var.w2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet j14 = e97.j1(document2);
                                    if (!hashSet2.contains(Long.valueOf(j14.id))) {
                                        hashSet2.add(Long.valueOf(j14.id));
                                        arrayList4.add(j14);
                                    }
                                }
                            }
                        }
                    }
                    arrayList2 = arrayList4;
                } else {
                    arrayList2 = arrayList;
                }
                byte b5 = (arrayList2 != null || arrayList2.isEmpty()) ? (byte) 0 : b;
                if (r24 == 0 || b5 != 0) {
                    k8 k8Var3 = new k8(lvb.H8, w73Var5, context);
                    k8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(k8Var3, j0f.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = vc8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    dfb dfbVar = new dfb(rc8Var.r, wc8Var.w2, tLObject, vc8Var.a, r24, arrayList2, w73Var5);
                    dfbVar.setOnClickListener(new cy5(rc8Var, dfbVar, (byte) 20));
                    dfbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(dfbVar, j0f.o(-1, -2));
                }
                return;
            }
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = qv7.p(wc8Var.v1, 0L, false);
            boolean d0 = NotificationsCustomSettingsActivity.d0(wc8Var.w2, wc8Var.v1);
            final w73 w73Var12 = w73Var8;
            long j2 = wc8Var.v1;
            int i17 = wc8Var.w2;
            if (j2 > 0) {
                ?? X12 = kh7.s1(i17).X1(Long.valueOf(wc8Var.v1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = kh7.s1(i17).M0(Long.valueOf(-wc8Var.v1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : bjc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str6 = trim;
            byte b6 = 5;
            if (bjc.C(wc8Var.v1) || wc8Var.C0()) {
                rc8Var = this;
                str4 = null;
                ujbVar = ujbVar3;
            } else {
                if (d0) {
                    j = 0;
                    ujbVar = ujbVar3;
                    b8 c6 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, ag6.M0(2131747537, null), false, w73Var12);
                    final byte b7 = 0;
                    user2 = user;
                    final TLRPC.Chat chat3 = chat;
                    z = false;
                    str4 = null;
                    chat2 = M03;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: pc8
                        public final /* synthetic */ rc8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b8 = b7;
                            String str7 = str6;
                            TLObject tLObject2 = chat3;
                            w73 w73Var13 = w73Var12;
                            String str8 = p;
                            rc8 rc8Var2 = this.b;
                            switch (b8) {
                                case 0:
                                    wc8 wc8Var2 = rc8Var2.x;
                                    kh7.s1(wc8Var2.w2).Z3.edit().putBoolean("stories_" + str8, false).apply();
                                    qv7.n(wc8Var2.w2).c0(wc8Var2.v1, 0L, true);
                                    u31 V = new c41(wc8Var2.W0, w73Var13).V(Arrays.asList(tLObject2), pl.U2(ag6.a0("NotificationsStoryMutedHint", null, 2131747536, str7)), null, null);
                                    V.a = 2;
                                    V.j();
                                    rc8 rc8Var3 = wc8Var2.n1;
                                    if (rc8Var3 != null) {
                                        rc8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    wc8 wc8Var3 = rc8Var2.x;
                                    kh7.s1(wc8Var3.w2).Z3.edit().putBoolean("stories_" + str8, true).apply();
                                    qv7.n(wc8Var3.w2).c0(wc8Var3.v1, 0L, true);
                                    u31 V2 = new c41(wc8Var3.W0, w73Var13).V(Arrays.asList(tLObject2), pl.U2(ag6.a0("NotificationsStoryUnmutedHint", null, 2131747533, str7)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    rc8 rc8Var4 = wc8Var3.n1;
                                    if (rc8Var4 != null) {
                                        rc8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    w73Var12 = w73Var12;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    user2 = user;
                    str4 = null;
                    j = 0;
                    ujbVar = ujbVar3;
                    final TLRPC.Chat chat4 = chat;
                    chat2 = M03;
                    z = false;
                    b8 c7 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, ag6.M0(2131747534, null), false, w73Var12);
                    final byte b8 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: pc8
                        public final /* synthetic */ rc8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b82 = b8;
                            String str7 = str6;
                            TLObject tLObject2 = chat4;
                            w73 w73Var13 = w73Var12;
                            String str8 = p;
                            rc8 rc8Var2 = this.b;
                            switch (b82) {
                                case 0:
                                    wc8 wc8Var2 = rc8Var2.x;
                                    kh7.s1(wc8Var2.w2).Z3.edit().putBoolean("stories_" + str8, false).apply();
                                    qv7.n(wc8Var2.w2).c0(wc8Var2.v1, 0L, true);
                                    u31 V = new c41(wc8Var2.W0, w73Var13).V(Arrays.asList(tLObject2), pl.U2(ag6.a0("NotificationsStoryMutedHint", null, 2131747536, str7)), null, null);
                                    V.a = 2;
                                    V.j();
                                    rc8 rc8Var3 = wc8Var2.n1;
                                    if (rc8Var3 != null) {
                                        rc8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    wc8 wc8Var3 = rc8Var2.x;
                                    kh7.s1(wc8Var3.w2).Z3.edit().putBoolean("stories_" + str8, true).apply();
                                    qv7.n(wc8Var3.w2).c0(wc8Var3.v1, 0L, true);
                                    u31 V2 = new c41(wc8Var3.W0, w73Var13).V(Arrays.asList(tLObject2), pl.U2(ag6.a0("NotificationsStoryUnmutedHint", null, 2131747533, str7)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    rc8 rc8Var4 = wc8Var3.n1;
                                    if (rc8Var4 != null) {
                                        rc8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    w73Var12 = w73Var12;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                sw6.d0(wc8Var.w2).P0(true);
                boolean z9 = (user2 == null || user2.contact || !sw6.d0(wc8Var.w2).I(wc8Var.v1)) ? z : true;
                if (wc8Var.v1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    z2 = (chat2 == null || ne2.r0(chat2)) ? z : true;
                    if (chat2 != null) {
                    }
                    z3 = z;
                }
                if (z9) {
                    rc8Var = this;
                    s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, ag6.M0(2131744346, str4), false, w73Var12).setOnClickListener(new mc8(rc8Var, (byte) 3));
                } else {
                    rc8Var = this;
                    if (z2) {
                        if (z3) {
                            b6 = 5;
                            s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, ag6.M0(2131743510, str4), false, w73Var12).setOnClickListener(new mc8(rc8Var, b6));
                        } else {
                            s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, ag6.M0(2131754138, str4), false, w73Var12).setOnClickListener(new mc8(rc8Var, (byte) 4));
                        }
                    }
                }
                b6 = 5;
            }
            if (vc8Var.f) {
                w73Var6 = w73Var12;
                ujbVar2 = ujbVar;
                final byte b9 = 1;
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, ag6.M0(2131746896, str4), false, w73Var12).setOnClickListener(new View.OnClickListener(rc8Var) { // from class: nc8
                    public final /* synthetic */ rc8 b;

                    {
                        this.b = rc8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        ujb ujbVar4 = ujbVar2;
                        rc8 rc8Var2 = this.b;
                        switch (b52) {
                            case 0:
                                rc8 rc8Var3 = rc8Var2.x.n1;
                                if (rc8Var3 != null) {
                                    rc8Var3.a();
                                }
                                ujbVar4.S();
                                break;
                            default:
                                rc8 rc8Var4 = rc8Var2.x.n1;
                                if (rc8Var4 != null) {
                                    rc8Var4.a();
                                }
                                ujbVar4.S();
                                break;
                        }
                    }
                });
            } else {
                w73Var6 = w73Var12;
                ujbVar2 = ujbVar;
            }
            if (kh7.s1(wc8Var.w2).N3() || !vc8Var.e) {
                i5 = -16777216;
                i6 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z10 = kh7.s1(wc8Var.w2).T3;
                int i18 = 2131744104;
                if (nic.h(wc8Var.w2).p()) {
                    if (z10) {
                        i8 = R.drawable.menu_quality_sd;
                        i18 = 2131744107;
                    } else {
                        i8 = R.drawable.menu_quality_hd;
                    }
                    String M05 = ag6.M0(i18, str4);
                    i6 = R.drawable.msg_gallery_locked2;
                    i5 = -16777216;
                    s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i8, M05, false, w73Var7).setOnClickListener(new w6(b6, wc8Var, z10));
                } else {
                    i5 = -16777216;
                    i6 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = wc8Var.getContext().getDrawable(i6);
                    i7 = -1;
                    drawable.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    lb8 lb8Var = new lb8(wc8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = pl.M(24.0f);
                    int M2 = pl.M(24.0f);
                    lb8Var.e = M;
                    lb8Var.f = M2;
                    int M3 = pl.M(1.0f);
                    int i19 = -pl.M(2.0f);
                    lb8Var.s = M3;
                    lb8Var.w = i19;
                    b8 c8 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, ag6.M0(2131744104, null), false, w73Var7);
                    c8.setOnClickListener(new eb8(wc8Var, (byte) 11));
                    c8.setIcon(lb8Var);
                    if (wc8Var.W2 && wc8Var.M2 && !vc8Var.f) {
                        if (nic.h(wc8Var.w2).p()) {
                            w73Var5 = w73Var6;
                            s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, ag6.M0(2131745601, null), false, w73Var5).setOnClickListener(new mc8(rc8Var, (byte) 6));
                        } else {
                            w73Var5 = w73Var6;
                            if (!kh7.s1(wc8Var.w2).N3()) {
                                context = context2;
                                Drawable drawable2 = context.getDrawable(i6);
                                drawable2.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, i7, i5), PorterDuff.Mode.MULTIPLY));
                                lb8 lb8Var2 = new lb8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                b8 c9 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, ag6.M0(2131745601, null), false, w73Var5);
                                c9.setIcon(lb8Var2);
                                c9.setOnClickListener(new d05(rc8Var, c9, ujbVar2, (byte) 14));
                            }
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        context = context2;
                    } else {
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        context = context2;
                        w73Var5 = w73Var6;
                    }
                    if (!kh7.s1(wc8Var.w2).N3() && !wc8Var.x1) {
                        wc8Var.u0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
                    }
                    if (wc8Var.O2) {
                        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, ag6.M0(2131751719, null), false, w73Var5).setOnClickListener(new mc8(rc8Var, (byte) 7));
                    }
                    if (wc8Var.O2) {
                        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, ag6.M0(2131752955, null), false, w73Var5).setOnClickListener(new mc8(rc8Var, (byte) 8));
                    }
                    storyItem4 = vc8Var.a;
                    if (storyItem4 != null) {
                        if (storyItem4.translated && TextUtils.equals(storyItem4.translatedLng, dbc.C0())) {
                            s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, ag6.M0(2131749050, null), false, w73Var5).setOnClickListener(new mc8(rc8Var, (byte) 9));
                        } else {
                            ncc nccVar = kh7.s1(wc8Var.w2).l4;
                            TL_stories.StoryItem storyItem11 = vc8Var.a;
                            nccVar.getClass();
                            if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !ux3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, dbc.C0())) || ((str5 = storyItem11.detectedLng) != null && !nccVar.w(str5)))) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, ag6.M0(2131743552, null), false, w73Var5).setOnClickListener(new mc8(rc8Var, (byte) 10));
                                rc8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, vc8Var.a);
                                if (!wc8Var.W2 && !bjc.C(wc8Var.v1) && !wc8Var.C0()) {
                                    s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, ag6.M0(2131745902, null), false, w73Var5).setOnClickListener(new oc8(rc8Var, ujbVar2, w73Var5));
                                }
                            }
                        }
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    rc8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, vc8Var.a);
                    if (!wc8Var.W2) {
                        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, ag6.M0(2131745902, null), false, w73Var5).setOnClickListener(new oc8(rc8Var, ujbVar2, w73Var5));
                    }
                }
            }
            i7 = -1;
            if (wc8Var.W2) {
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            context = context2;
            w73Var5 = w73Var6;
            if (!kh7.s1(wc8Var.w2).N3()) {
                wc8Var.u0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (wc8Var.O2) {
            }
            if (wc8Var.O2) {
            }
            storyItem4 = vc8Var.a;
            if (storyItem4 != null) {
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            rc8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, vc8Var.a);
            if (!wc8Var.W2) {
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        arrayList = null;
        b = 1;
        if (vc8Var != null) {
        }
        if (vc8Var == null) {
        }
        if (arrayList2 != null) {
        }
        if (r24 == 0) {
        }
        k8 k8Var32 = new k8(lvb.H8, w73Var5, context);
        k8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(k8Var32, j0f.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = vc8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        dfb dfbVar2 = new dfb(rc8Var.r, wc8Var.w2, tLObject, vc8Var.a, r24, arrayList2, w73Var5);
        dfbVar2.setOnClickListener(new cy5(rc8Var, dfbVar2, (byte) 20));
        dfbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(dfbVar2, j0f.o(-1, -2));
    }

    @Override // g9
    public final void k() {
        if (!this.c && !this.w[0]) {
            pl.e3(new ic8(this, (byte) 3));
        }
        wc8 wc8Var = this.x;
        wc8Var.n1 = null;
        wc8Var.m1 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        vc8 vc8Var;
        boolean z2 = this.f;
        wc8 wc8Var = this.x;
        if (!z2 || ((vc8Var = wc8Var.I1) != null && vc8Var.b != null)) {
            wc8Var.w3 = null;
            wc8Var.x3 = null;
            return;
        }
        Context context = wc8Var.getContext();
        up8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final cq4 cq4Var = new cq4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 17);
        z17 z17Var = new z17((byte) 22);
        b8[] b8VarArr = new b8[5];
        z17Var.d = b8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        z17Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, ag6.M0(2131753741, null), false, null);
        c.setOnClickListener(new v70(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(pl.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (ag6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pl.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        w7 w7Var = new w7(context, null);
        z17Var.c = w7Var;
        w7Var.setMinimumWidth(pl.M(196.0f));
        w7Var.setDrawShadow(false);
        w7Var.setBackgroundColor(-14540254);
        w7Var.setTextColor(-1);
        w7Var.setOnValueChange(new ba2(cq4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(w7Var, j0f.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(pl.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (ag6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = pl.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        b8 c2 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, ag6.M0(2131744861, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: ui2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                cq4 cq4Var2 = cq4Var;
                switch (b3) {
                    case 0:
                        cq4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        cq4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        cq4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        cq4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        cq4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        b8VarArr[0] = c2;
        b8 c3 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, ag6.M0(2131744864, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: ui2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                cq4 cq4Var2 = cq4Var;
                switch (b32) {
                    case 0:
                        cq4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        cq4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        cq4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        cq4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        cq4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        b8VarArr[1] = c3;
        b8 c4 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, ag6.M0(2131744865, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: ui2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                cq4 cq4Var2 = cq4Var;
                switch (b32) {
                    case 0:
                        cq4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        cq4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        cq4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        cq4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        cq4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        b8VarArr[2] = c4;
        b8 c5 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, ag6.M0(2131744868, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: ui2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                cq4 cq4Var2 = cq4Var;
                switch (b32) {
                    case 0:
                        cq4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        cq4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        cq4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        cq4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        cq4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        b8VarArr[3] = c5;
        b8 c6 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, ag6.M0(2131744862, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: ui2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                cq4 cq4Var2 = cq4Var;
                switch (b32) {
                    case 0:
                        cq4Var2.c0(true, true, 0.2f);
                        break;
                    case 1:
                        cq4Var2.c0(true, true, 0.5f);
                        break;
                    case 2:
                        cq4Var2.c0(true, true, 1.0f);
                        break;
                    case 3:
                        cq4Var2.c0(true, true, 1.5f);
                        break;
                    default:
                        cq4Var2.c0(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        b8VarArr[4] = c6;
        wc8Var.w3 = z17Var;
        z17Var.E0(true, ujb.B1);
        Context context2 = wc8Var.getContext();
        w73 w73Var = this.d;
        b8 b8Var = new b8(0, w73Var, context2, false, false);
        wc8Var.x3 = b8Var;
        b8Var.j(ag6.M0(2131744869, null), R.drawable.msg_speed, null);
        wc8Var.i1(true);
        wc8Var.x3.setMinimumWidth(pl.M(196.0f));
        wc8Var.x3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(wc8Var.x3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) wc8Var.x3.getLayoutParams();
        if (ag6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = pl.M(48.0f);
        wc8Var.x3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) wc8Var.w3.b);
        b8 b8Var2 = wc8Var.x3;
        b8Var2.Q = new lc8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        b8Var2.setOnClickListener(new mc8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            k8 k8Var = new k8(lvb.H8, w73Var, wc8Var.getContext());
            k8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(k8Var, j0f.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        wc8 wc8Var = this.x;
        if (!wc8Var.x1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = kh7.s1(wc8Var.w2).M0(Long.valueOf(-wc8Var.v1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = kh7.s1(wc8Var.w2).N0(M0.id);
        if (N0 == null) {
            N0 = ak7.a0(wc8Var.w2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, ag6.M0(2131743135, null), false, this.d).setOnClickListener(new kg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 14));
    }
}
