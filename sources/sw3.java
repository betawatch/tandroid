// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sw3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public sw3(kwb kwbVar) {
        this.a = (byte) 1;
        this.c = kwbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        fi6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((kwb) this.c).k0 == null || ((String) this.b) == null || vm9.d0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((vw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                kwb kwbVar = (kwb) obj;
                vtb vtbVar = kwbVar.m0;
                if (kwbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (kwbVar.w() && kwbVar.a()) {
                            if (!kwbVar.B()) {
                                CharSequence q = kwbVar.q();
                                if (q != null) {
                                    bm.g(q);
                                }
                            }
                            kwbVar.t();
                            kwbVar.e(true);
                            bbf bbfVar = kwbVar.D;
                            if (bbfVar != null) {
                                bbfVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!kwbVar.I() && (r = kwbVar.r(kwbVar.W, false)) != null) {
                            kwbVar.u = 0;
                            kwbVar.v = r.length();
                            kwbVar.t();
                            kwbVar.v();
                            bm.r(vtbVar);
                            bm.f3(vtbVar);
                        }
                    } else if (itemId == 3) {
                        if (kwbVar.k0 != null) {
                            String language = fi6.D0().y.getLanguage();
                            wt wtVar = kwbVar.k0;
                            CharSequence q2 = kwbVar.q();
                            String str = (String) this.b;
                            vtb vtbVar2 = new vtb(this, (byte) 4);
                            o oVar = wtVar.a;
                            qdc.M0(oVar.M, oVar.N, str, language, q2, null, vtbVar2);
                        }
                        kwbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (kwbVar.w()) {
                            fwb fwbVar = kwbVar.W;
                            xa7 messageObject = fwbVar instanceof yd2 ? ((yd2) fwbVar).getMessageObject() : null;
                            if (messageObject != null && kwbVar.q() != null) {
                                kwbVar.H(kwbVar.u, kwbVar.v, messageObject);
                                kwbVar.e(true);
                            }
                        }
                        kwbVar.t();
                    } else if (itemId == 16908320) {
                        kwbVar.C();
                        kwbVar.t();
                    } else if (itemId == 16908322) {
                        kwbVar.G();
                        kwbVar.t();
                    } else {
                        kwbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((vw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, fi6.M0(2131746082, null));
                menu.add(0, 3, 2, fi6.M0(2131743514, null));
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
                ((vw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        kwb kwbVar;
        fwb fwbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((kwb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((kwb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (fwbVar = (kwbVar = (kwb) this.c).W) != null) {
                    CharSequence r = kwbVar.r(fwbVar, false);
                    if (!((kwb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((kwb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        kwb kwbVar2 = (kwb) this.c;
                        if (kwbVar2.Z || (kwbVar2.u <= 0 && kwbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((kwb) this.c) instanceof uq9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    kwb kwbVar3 = (kwb) this.c;
                    if (kwbVar3 instanceof uq9) {
                        try {
                            jwb jwbVar = kwbVar3.C;
                            context = jwbVar != null ? jwbVar.getContext() : a.b;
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
                kwb kwbVar4 = (kwb) this.c;
                if (kwbVar4.k0 == null || kwbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    q2f.b(((kwb) this.c).q().toString(), new wvb(this, menu), new wvb(this, menu), false);
                }
                return true;
        }
    }

    public sw3(vw3 vw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = vw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
