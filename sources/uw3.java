// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uw3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public uw3(rwb rwbVar) {
        this.a = (byte) 1;
        this.c = rwbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        hi6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((rwb) this.c).k0 == null || ((String) this.b) == null || ym9.d0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((xw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                rwb rwbVar = (rwb) obj;
                cub cubVar = rwbVar.m0;
                if (rwbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (rwbVar.w() && rwbVar.a()) {
                            if (!rwbVar.B()) {
                                CharSequence q = rwbVar.q();
                                if (q != null) {
                                    bm.g(q);
                                }
                            }
                            rwbVar.t();
                            rwbVar.e(true);
                            lbf lbfVar = rwbVar.D;
                            if (lbfVar != null) {
                                lbfVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!rwbVar.I() && (r = rwbVar.r(rwbVar.W, false)) != null) {
                            rwbVar.u = 0;
                            rwbVar.v = r.length();
                            rwbVar.t();
                            rwbVar.v();
                            bm.r(cubVar);
                            bm.f3(cubVar);
                        }
                    } else if (itemId == 3) {
                        if (rwbVar.k0 != null) {
                            String language = hi6.D0().y.getLanguage();
                            wt wtVar = rwbVar.k0;
                            CharSequence q2 = rwbVar.q();
                            String str = (String) this.b;
                            cub cubVar2 = new cub(this, (byte) 4);
                            o oVar = wtVar.a;
                            xdc.M0(oVar.M, oVar.N, str, language, q2, null, cubVar2);
                        }
                        rwbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (rwbVar.w()) {
                            mwb mwbVar = rwbVar.W;
                            ab7 messageObject = mwbVar instanceof yd2 ? ((yd2) mwbVar).getMessageObject() : null;
                            if (messageObject != null && rwbVar.q() != null) {
                                rwbVar.H(rwbVar.u, rwbVar.v, messageObject);
                                rwbVar.e(true);
                            }
                        }
                        rwbVar.t();
                    } else if (itemId == 16908320) {
                        rwbVar.C();
                        rwbVar.t();
                    } else if (itemId == 16908322) {
                        rwbVar.G();
                        rwbVar.t();
                    } else {
                        rwbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((xw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, hi6.M0(2131746082, null));
                menu.add(0, 3, 2, hi6.M0(2131743514, null));
                menu.add(0, android.R.id.cut, 3, android.R.string.cut);
                menu.add(0, android.R.id.paste, 4, android.R.string.paste);
                menu.add(0, android.R.id.selectAll, 5, android.R.string.selectAll);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((xw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        rwb rwbVar;
        mwb mwbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((rwb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((rwb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (mwbVar = (rwbVar = (rwb) this.c).W) != null) {
                    CharSequence r = rwbVar.r(mwbVar, false);
                    if (!((rwb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((rwb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        rwb rwbVar2 = (rwb) this.c;
                        if (rwbVar2.Z || (rwbVar2.u <= 0 && rwbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((rwb) this.c) instanceof xq9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    rwb rwbVar3 = (rwb) this.c;
                    if (rwbVar3 instanceof xq9) {
                        try {
                            qwb qwbVar = rwbVar3.C;
                            context = qwbVar != null ? qwbVar.getContext() : a.b;
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                rwb rwbVar4 = (rwb) this.c;
                if (rwbVar4.k0 == null || rwbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    a3f.b(((rwb) this.c).q().toString(), new dwb(this, menu), new dwb(this, menu), false);
                }
                return true;
        }
    }

    public uw3(xw3 xw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = xw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
