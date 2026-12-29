// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oxf extends bh9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oxf(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                if (ci9Var.f != 0) {
                }
                break;
        }
        return true;
    }

    @Override // gh9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((WallpapersListActivity) obj).a;
            default:
                return ((pjf) obj).h.size();
        }
    }

    @Override // gh9
    public final long c(int i) {
        switch (this.c) {
            case 1:
                return ((mjf) ((pjf) this.e).h.get(i)).a;
            default:
                return super.c(i);
        }
    }

    @Override // gh9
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
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        int i2;
        long j;
        Object obj;
        m4d m4dVar;
        String str;
        gva gvaVar;
        n4d n4dVar;
        ojf ojfVar;
        byte b = this.c;
        boolean z = false;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj2;
                ArrayList arrayList = wallpapersListActivity.e0;
                int i3 = ci9Var.f;
                View view = ci9Var.a;
                if (i3 != 0) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            fje fjeVar = (fje) view;
                            if (i == wallpapersListActivity.f) {
                                fjeVar.setText(fj6.M0(2131745633, null));
                                break;
                            } else if (i == wallpapersListActivity.n) {
                                fjeVar.setText("Upload your own background for the channel.");
                                break;
                            }
                        }
                    } else {
                        owf owfVar = (owf) view;
                        int i4 = i - wallpapersListActivity.c;
                        byte b2 = wallpapersListActivity.R;
                        int i5 = i4 * b2;
                        owfVar.d(b2, i5 == 0, i5 / b2 == wallpapersListActivity.d - 1);
                        for (int i6 = 0; i6 < wallpapersListActivity.R; i6++) {
                            int i7 = i5 + i6;
                            Object obj3 = i7 < arrayList.size() ? arrayList.get(i7) : null;
                            if (obj3 instanceof q4d) {
                                q4d q4dVar = (q4d) obj3;
                                tle tleVar = yle.I.m0;
                                obj = (wallpapersListActivity.S.equals(q4dVar.slug) && (!wallpapersListActivity.S.equals(q4dVar.slug) || (n4dVar = q4dVar.settings) == null || (wallpapersListActivity.T == yle.a1(n4dVar.background_color) && wallpapersListActivity.U == yle.a1(q4dVar.settings.second_background_color) && wallpapersListActivity.V == yle.a1(q4dVar.settings.third_background_color) && wallpapersListActivity.W == yle.a1(q4dVar.settings.fourth_background_color) && (wallpapersListActivity.U == 0 || wallpapersListActivity.V != 0 || wallpapersListActivity.X == nm.u1(q4dVar.settings.rotation, false) || !q4dVar.pattern || Math.abs(yle.U0(((float) q4dVar.settings.intensity) / 100.0f) - wallpapersListActivity.Y) <= 0.001f)))) ? q4dVar : null;
                                j = q4dVar.id;
                            } else {
                                j = 0;
                                if (obj3 instanceof mxf) {
                                    mxf mxfVar = (mxf) obj3;
                                    if (!"d".equals(mxfVar.a) || (str = wallpapersListActivity.S) == null || !str.equals(mxfVar.a)) {
                                        if (mxfVar.b == wallpapersListActivity.T) {
                                            int i8 = mxfVar.c;
                                            int i9 = wallpapersListActivity.U;
                                            if (i8 == i9) {
                                                if (mxfVar.d == wallpapersListActivity.V) {
                                                    if (mxfVar.e == wallpapersListActivity.W) {
                                                        if (i9 != 0) {
                                                            break;
                                                        }
                                                        if ("c".equals(wallpapersListActivity.S)) {
                                                            break;
                                                        }
                                                        if (!"c".equals(wallpapersListActivity.S)) {
                                                            if (TextUtils.equals(wallpapersListActivity.S, mxfVar.a)) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        obj = null;
                                        m4dVar = mxfVar.k;
                                        if (m4dVar != null) {
                                            j = m4dVar.id;
                                        }
                                    }
                                    obj = obj3;
                                    m4dVar = mxfVar.k;
                                    if (m4dVar != null) {
                                    }
                                } else {
                                    obj = ((obj3 instanceof nxf) && wallpapersListActivity.S.equals(((nxf) obj3).a)) ? obj3 : null;
                                }
                            }
                            owfVar.e(obj3, wallpapersListActivity.r ? 1 : 0, i6, obj);
                            gvaVar = ((e) wallpapersListActivity).simpleActionBar;
                            if (gvaVar.N()) {
                                owfVar.c(i6, wallpapersListActivity.i0.indexOfKey(j) >= 0, !wallpapersListActivity.j0);
                            } else {
                                owfVar.c(i6, false, !wallpapersListActivity.j0);
                            }
                        }
                        break;
                    }
                } else {
                    pie pieVar = (pie) view;
                    i2 = wallpapersListActivity.uploadImageRow;
                    if (i == i2) {
                        pieVar.o(R.drawable.msg_photos, fj6.M0(2131745179, null), true);
                        break;
                    } else if (i == wallpapersListActivity.b) {
                        pieVar.o(R.drawable.msg_palette, fj6.M0(2131745061, null), false);
                        break;
                    } else if (i == wallpapersListActivity.e) {
                        pieVar.k(fj6.M0(2131745636, null), false);
                        break;
                    } else if (i == wallpapersListActivity.h) {
                        pieVar.o(R.drawable.msg_background, "Choose from gallery", false);
                        pieVar.j(10);
                        break;
                    }
                }
                break;
            default:
                njf njfVar = (njf) ci9Var.a;
                pjf pjfVar = (pjf) obj2;
                mjf mjfVar = (mjf) pjfVar.h.get(i);
                njfVar.a = mjfVar;
                njfVar.setContentDescription(mjfVar.b);
                njfVar.setAlpha(1.0f);
                njfVar.requestLayout();
                if (pjfVar.q0 && (ojfVar = pjfVar.H) != null && ojfVar.l(i)) {
                    z = true;
                }
                njfVar.setReordering(z);
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View pieVar;
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    pieVar = new pie(context);
                } else if (i != 3) {
                    pieVar = new t32(this, context, (byte) 1);
                    pieVar.setTag(-33024);
                } else {
                    pieVar = new fje(context);
                }
                return new mg9(pieVar);
            default:
                return new mg9(new njf((pjf) this.e, context));
        }
    }
}
