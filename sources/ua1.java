// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class ua1 implements zy5, Serializable {
    public static final Object NO_RECEIVER = ta1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient zy5 reflected;
    private final String signature;

    public ua1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // zy5
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // zy5
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public zy5 compute() {
        zy5 zy5Var = this.reflected;
        if (zy5Var != null) {
            return zy5Var;
        }
        zy5 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public zy5 computeReflected() {
        kb9.a.getClass();
        return this;
    }

    @Override // yy5
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public az5 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return kb9.a(cls);
        }
        kb9.a.getClass();
        return new vw7(cls);
    }

    @Override // zy5
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract zy5 getReflected();

    @Override // zy5
    public ez5 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // zy5
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // zy5
    public fz5 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // zy5
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // zy5
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // zy5
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
