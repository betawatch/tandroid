// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ew3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public ew3(xub xubVar) {
        this.a = (byte) 1;
        this.c = xubVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        jh6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((xub) this.c).k0 == null || ((String) this.b) == null || sl9.d0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (((hw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                xub xubVar = (xub) obj;
                hub hubVar = xubVar.m0;
                if (xubVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (xubVar.w() && xubVar.a()) {
                            if (!xubVar.B()) {
                                CharSequence q = xubVar.q();
                                if (q != null) {
                                    am.g(q);
                                }
                            }
                            xubVar.t();
                            xubVar.e(true);
                            h9f h9fVar = xubVar.D;
                            if (h9fVar != null) {
                                h9fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!xubVar.I() && (r = xubVar.r(xubVar.W, false)) != null) {
                            xubVar.u = 0;
                            xubVar.v = r.length();
                            xubVar.t();
                            xubVar.v();
                            am.r(hubVar);
                            am.f3(hubVar);
                        }
                    } else if (itemId == 3) {
                        if (xubVar.k0 != null) {
                            String language = jh6.D0().y.getLanguage();
                            vt vtVar = xubVar.k0;
                            CharSequence q2 = xubVar.q();
                            String str = (String) this.b;
                            hub hubVar2 = new hub(this, b2);
                            o oVar = vtVar.a;
                            xbc.M0(oVar.M, oVar.N, str, language, q2, null, hubVar2);
                        }
                        xubVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (xubVar.w()) {
                            sub subVar = xubVar.W;
                            ca7 messageObject = subVar instanceof td2 ? ((td2) subVar).getMessageObject() : null;
                            if (messageObject != null && xubVar.q() != null) {
                                xubVar.H(xubVar.u, xubVar.v, messageObject);
                                xubVar.e(true);
                            }
                        }
                        xubVar.t();
                    } else if (itemId == 16908320) {
                        xubVar.C();
                        xubVar.t();
                    } else if (itemId == 16908322) {
                        xubVar.G();
                        xubVar.t();
                    } else {
                        xubVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((hw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, jh6.M0(2131746098, null));
                menu.add(0, 3, 2, jh6.M0(2131743530, null));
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
                ((hw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        xub xubVar;
        sub subVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((xub) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((xub) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (subVar = (xubVar = (xub) this.c).W) != null) {
                    CharSequence r = xubVar.r(subVar, false);
                    if (!((xub) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((xub) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        xub xubVar2 = (xub) this.c;
                        if (xubVar2.Z || (xubVar2.u <= 0 && xubVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((xub) this.c) instanceof qp9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    xub xubVar3 = (xub) this.c;
                    if (xubVar3 instanceof qp9) {
                        try {
                            wub wubVar = xubVar3.C;
                            context = wubVar != null ? wubVar.getContext() : a.b;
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
                xub xubVar4 = (xub) this.c;
                if (xubVar4.k0 == null || xubVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    q0f.b(((xub) this.c).q().toString(), new jub(this, menu), new jub(this, menu), false);
                }
                return true;
        }
    }

    public ew3(hw3 hw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = hw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
