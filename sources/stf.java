// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class stf extends jf9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final /* synthetic */ Object e;

    public /* synthetic */ stf(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                if (kg9Var.f != 0) {
                }
                break;
        }
        return true;
    }

    @Override // of9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((WallpapersListActivity) obj).a;
            default:
                return ((sff) obj).h.size();
        }
    }

    @Override // of9
    public final long c(int i) {
        switch (this.c) {
            case 1:
                return ((pff) ((sff) this.e).h.get(i)).a;
            default:
                return super.c(i);
        }
    }

    @Override // of9
    public final int d(int i) {
        int i2;
        switch (this.c) {
            case 0:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.e;
                i2 = wallpapersListActivity.uploadImageRow;
                if (i != i2 && i != wallpapersListActivity.h && i != wallpapersListActivity.b && i != wallpapersListActivity.e) {
                    if (i == wallpapersListActivity.f || i == wallpapersListActivity.n) {
                    }
                }
                break;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x015b, code lost:
    
        if (r6.f == r13.X) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0169, code lost:
    
        if (r6.a == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0185, code lost:
    
        if (((int) (r6.h * 100.0f)) == ((int) (r13.Y * 100.0f))) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018e  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        int i2;
        long j;
        Object obj;
        s1d s1dVar;
        String str;
        mta mtaVar;
        t1d t1dVar;
        rff rffVar;
        byte b = this.c;
        boolean z = false;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj2;
                ArrayList arrayList = wallpapersListActivity.e0;
                int i3 = kg9Var.f;
                View view = kg9Var.a;
                if (i3 != 0) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            jge jgeVar = (jge) view;
                            if (i == wallpapersListActivity.f) {
                                jgeVar.setText(ki6.M0(2131745666, null));
                                break;
                            } else if (i == wallpapersListActivity.n) {
                                jgeVar.setText("Upload your own background for the channel.");
                                break;
                            }
                        }
                    } else {
                        usf usfVar = (usf) view;
                        int i4 = i - wallpapersListActivity.c;
                        byte b2 = wallpapersListActivity.R;
                        int i5 = i4 * b2;
                        usfVar.d(b2, i5 == 0, i5 / b2 == wallpapersListActivity.d - 1);
                        for (int i6 = 0; i6 < wallpapersListActivity.R; i6++) {
                            int i7 = i5 + i6;
                            Object obj3 = i7 < arrayList.size() ? arrayList.get(i7) : null;
                            if (obj3 instanceof w1d) {
                                w1d w1dVar = (w1d) obj3;
                                vie vieVar = aje.I.m0;
                                obj = (wallpapersListActivity.S.equals(w1dVar.slug) && (!wallpapersListActivity.S.equals(w1dVar.slug) || (t1dVar = w1dVar.settings) == null || (wallpapersListActivity.T == aje.a1(t1dVar.background_color) && wallpapersListActivity.U == aje.a1(w1dVar.settings.second_background_color) && wallpapersListActivity.V == aje.a1(w1dVar.settings.third_background_color) && wallpapersListActivity.W == aje.a1(w1dVar.settings.fourth_background_color) && (wallpapersListActivity.U == 0 || wallpapersListActivity.V != 0 || wallpapersListActivity.X == nm.u1(w1dVar.settings.rotation, false) || !w1dVar.pattern || Math.abs(aje.U0(((float) w1dVar.settings.intensity) / 100.0f) - wallpapersListActivity.Y) <= 0.001f)))) ? w1dVar : null;
                                j = w1dVar.id;
                            } else {
                                j = 0;
                                if (obj3 instanceof qtf) {
                                    qtf qtfVar = (qtf) obj3;
                                    if (!"d".equals(qtfVar.a) || (str = wallpapersListActivity.S) == null || !str.equals(qtfVar.a)) {
                                        if (qtfVar.b == wallpapersListActivity.T) {
                                            int i8 = qtfVar.c;
                                            int i9 = wallpapersListActivity.U;
                                            if (i8 == i9) {
                                                if (qtfVar.d == wallpapersListActivity.V) {
                                                    if (qtfVar.e == wallpapersListActivity.W) {
                                                        if (i9 != 0) {
                                                            break;
                                                        }
                                                        if ("c".equals(wallpapersListActivity.S)) {
                                                            break;
                                                        }
                                                        if (!"c".equals(wallpapersListActivity.S)) {
                                                            if (TextUtils.equals(wallpapersListActivity.S, qtfVar.a)) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        obj = null;
                                        s1dVar = qtfVar.k;
                                        if (s1dVar != null) {
                                            j = s1dVar.id;
                                        }
                                    }
                                    obj = obj3;
                                    s1dVar = qtfVar.k;
                                    if (s1dVar != null) {
                                    }
                                } else {
                                    obj = ((obj3 instanceof rtf) && wallpapersListActivity.S.equals(((rtf) obj3).a)) ? obj3 : null;
                                }
                            }
                            usfVar.e(obj3, wallpapersListActivity.r ? 1 : 0, i6, obj);
                            mtaVar = ((e) wallpapersListActivity).simpleActionBar;
                            if (mtaVar.N()) {
                                usfVar.c(i6, wallpapersListActivity.i0.indexOfKey(j) >= 0, !wallpapersListActivity.j0);
                            } else {
                                usfVar.c(i6, false, !wallpapersListActivity.j0);
                            }
                        }
                        break;
                    }
                } else {
                    tfe tfeVar = (tfe) view;
                    i2 = wallpapersListActivity.uploadImageRow;
                    if (i == i2) {
                        tfeVar.o(R.drawable.msg_photos, ki6.M0(2131745212, null), true);
                        break;
                    } else if (i == wallpapersListActivity.b) {
                        tfeVar.o(R.drawable.msg_palette, ki6.M0(2131745094, null), false);
                        break;
                    } else if (i == wallpapersListActivity.e) {
                        tfeVar.k(ki6.M0(2131745669, null), false);
                        break;
                    } else if (i == wallpapersListActivity.h) {
                        tfeVar.o(R.drawable.msg_background, "Choose from gallery", false);
                        tfeVar.j(10);
                        break;
                    }
                }
                break;
            default:
                qff qffVar = (qff) kg9Var.a;
                sff sffVar = (sff) obj2;
                pff pffVar = (pff) sffVar.h.get(i);
                qffVar.a = pffVar;
                qffVar.setContentDescription(pffVar.b);
                qffVar.setAlpha(1.0f);
                qffVar.requestLayout();
                if (sffVar.q0 && (rffVar = sffVar.H) != null && rffVar.l(i)) {
                    z = true;
                }
                qffVar.setReordering(z);
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View tfeVar;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    tfeVar = new tfe(context);
                } else if (i != 3) {
                    tfeVar = new s32(this, context, (byte) 1);
                    tfeVar.setTag(-33024);
                } else {
                    tfeVar = new jge(context);
                }
                return new ue9(tfeVar);
            default:
                return new ue9(new qff((sff) this.e, context));
        }
    }
}
